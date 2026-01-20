package tech.chilo.avis.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import tech.chilo.avis.entite.Avis;
import tech.chilo.avis.entite.Utilisateur;
import tech.chilo.avis.service.AvisService;

import java.util.List;

@RestController
@RequestMapping("avis")
public class AvisController {

    private final AvisService avisService;

    public AvisController(AvisService avisService) {
        this.avisService = avisService;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public void creer(@RequestBody Avis avis){

      Utilisateur utilisateur = (Utilisateur) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
      avis.setUtilisateur(utilisateur);
        this.avisService.creer(avis);
    }


//    @PostMapping
//    public void liste(){
//
//        this.avisService.liste();
//    }


    @PreAuthorize("hasAuthority('ROLE_ADMINISTRATEUR')")
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Avis> liste(){

       return this.avisService.liste();
    }


}
