package tech.chilo.avis.controller;

import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.chilo.avis.entite.Avis;
import tech.chilo.avis.entite.Utilisateur;
import tech.chilo.avis.service.UtilisateurService;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("utilisateur")
public class UtilisateurController {

    UtilisateurService utilisateurService;

    @PreAuthorize("hasAnyAuthority('ADMINISTRATEUR_READ','MANAGER_READ')")
    @GetMapping
    public List<Utilisateur> liste(){

        return this.utilisateurService.liste();
    }

}
