package tech.chilo.avis.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import tech.chilo.avis.dto.USerRegistrationDto;
import tech.chilo.avis.enums.TypeDeRole;
import tech.chilo.avis.entite.Role;
import tech.chilo.avis.entite.Utilisateur;
import tech.chilo.avis.entite.Validation;
import tech.chilo.avis.repository.UtilisateurRepository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service


public class UtilisateurService implements UserDetailsService {


    private final UtilisateurRepository utilisateurRepository;

    private final ValidationService validationService;

    private final BCryptPasswordEncoder passwordEncoder;

    private final UserMapper userMapper;


    public UtilisateurService(UtilisateurRepository utilisateurRepository, ValidationService validationService, BCryptPasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.utilisateurRepository = utilisateurRepository;
        this.validationService = validationService;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    public void inscription(USerRegistrationDto dto){

        Utilisateur utilisateur = userMapper.toEntity(dto);

        Optional<Utilisateur> utilisateurOptional = this.utilisateurRepository.findByPhone(utilisateur.getPhone());

        if(utilisateurOptional.isPresent()){
            throw new RuntimeException("Votre numero de telephone est dejas associer a un compte ");
        }

        String phoneCrypte = this.passwordEncoder.encode(utilisateur.getPhone());
        utilisateur.setPhone(phoneCrypte);

        Role roleUtilisateur = new Role();
        roleUtilisateur.setLibelle(TypeDeRole.UTILISATEUR);
        utilisateur.setRole(roleUtilisateur);
        utilisateur =  this.utilisateurRepository.save(utilisateur);
        this.validationService.enregistrer(utilisateur);
    }

    public void activation(Map<String, String> activation) {
        Validation validation = this.validationService.lireEnFonctionDuCode(activation.get("code"));

        if(Instant.now().isAfter(validation.getExpiration())){
            throw new RuntimeException("Votre code a expirer , <br/> demandez un nouveau !!!");
        }

       Utilisateur utilisateurActiver =  this.utilisateurRepository.findById(validation.getUtilisateur()
                .getId()).orElseThrow(()-> new RuntimeException("Utilisateur inconue"));
        utilisateurActiver.setActif(true);

        this.utilisateurRepository.save(utilisateurActiver);

    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return this.utilisateurRepository.findByPhone(username)
                .orElseThrow(
                        () -> new
                                UsernameNotFoundException("aucun utilisateur ne correspond a cette identifiant ") );

    }

    public void modifierMotDePasse(Map<String, String> parametres) {
        Utilisateur utilisateur = (Utilisateur) this.loadUserByUsername(parametres.get("email"));
        this.validationService.enregistrer(utilisateur);
    }

    public void nouveauMotDePasse(Map<String, String> parametres) {
        Utilisateur utilisateur = (Utilisateur) this.loadUserByUsername(parametres.get("email"));
        final Validation validation = validationService.lireEnFonctionDuCode(parametres.get("code"));
        if(validation.getUtilisateur().getPhone().equals(utilisateur.getPhone())) {
            String mdpCrypte = this.passwordEncoder.encode(parametres.get("password"));
//            utilisateur.setMdp(mdpCrypte);
            this.utilisateurRepository.save(utilisateur);
        }
    }


    public List<Utilisateur> liste() {
        final Iterable<Utilisateur> utilisateurIterable = this.utilisateurRepository.findAll();
        List<Utilisateur> utilisateurs = new ArrayList<>();
        for (Utilisateur utilisateur:utilisateurIterable){
            utilisateurs.add(utilisateur);
        }
        return utilisateurs;

    }
}
