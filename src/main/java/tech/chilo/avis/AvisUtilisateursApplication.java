package tech.chilo.avis;

import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.crypto.password.PasswordEncoder;
import tech.chilo.avis.entite.Role;
import tech.chilo.avis.entite.Utilisateur;
import tech.chilo.avis.enums.TypeDeRole;
import tech.chilo.avis.repository.UtilisateurRepository;

@AllArgsConstructor
@EnableScheduling
@SpringBootApplication
public class AvisUtilisateursApplication implements CommandLineRunner {
	UtilisateurRepository utilisateurRepository;
	PasswordEncoder passwordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(AvisUtilisateursApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

//		Utilisateur manager = Utilisateur.builder()
//				.actif(true)
//				.nom("manager")
//				.mdp(passwordEncoder.encode("manager"))
//				.phone("manager@gmail.com")
//				.role(
//						Role.builder()
//								.libelle(TypeDeRole.MANAGER)
//								.build()
//				)
//				.build();
//
//		manager = this.utilisateurRepository.findByEmail("manager@gmail.com").orElse(manager);
//		this.utilisateurRepository.save(manager);
//
//
//		Utilisateur admin = Utilisateur.builder()
//				.actif(true)
//				.nom("admin")
//				.mdp(passwordEncoder.encode("admin"))
//				.phone("admin@gmail.com")
//				.role(
//						Role.builder()
//								.libelle(TypeDeRole.ADMINISTRATEUR)
//								.build()
//				)
//				.build();
//
//	 admin = this.utilisateurRepository.findByEmail("admin@gmail.com").orElse(admin);
//			this.utilisateurRepository.save(admin);
//


	}
}
