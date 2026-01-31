package tech.chilo.avis.controller;


import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import tech.chilo.avis.dto.AuthentificationDTO;
import tech.chilo.avis.dto.USerRegistrationDto;
import tech.chilo.avis.entite.Utilisateur;
import tech.chilo.avis.securite.JwtService;
import tech.chilo.avis.service.UtilisateurService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
public class CompteController {

    private final AuthenticationManager authenticationManager;
    private final UtilisateurService utilisateurService;
    private final JwtService jwtService;

    public CompteController(JwtService jwtService, UtilisateurService utilisateurService, AuthenticationManager authenticationManager) {
        this.jwtService = jwtService;
        this.utilisateurService = utilisateurService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping(path = "inscription")
    public void inscription(@RequestBody @Valid USerRegistrationDto dto,HttpServletResponse response){
      log.info("inscription");

      //this.utilisateurService.inscription(dto);

      Map<String, String> tokens = this.jwtService.generate(dto.phone());


        // Création du cookie ACCESS TOKEN
        Cookie accessTokenCookie = new Cookie(
                "access_token",
                tokens.get("bearer") // ton JWT
        );

        accessTokenCookie.setHttpOnly(true);
        accessTokenCookie.setSecure(false); // true en HTTPS
        accessTokenCookie.setPath("/");
        accessTokenCookie.setMaxAge(5 * 60); // 15 minutes

        // Création du cookie REFRESH TOKEN
        Cookie refreshTokenCookie = new Cookie(
                "refresh_token",
                tokens.get("refresh") // ton JWT
        );

        refreshTokenCookie.setHttpOnly(true);
        refreshTokenCookie.setSecure(false); // true en HTTPS
        refreshTokenCookie.setPath("/");
        refreshTokenCookie.setMaxAge(15 * 60); // 15 minutes

        response.addCookie(accessTokenCookie);
        response.addCookie(refreshTokenCookie);

        log.info(accessTokenCookie.getValue());
        log.info(refreshTokenCookie.getValue());



    }


    @PostMapping(path = "activation")
    public void activation(@RequestBody Map<String, String> activation){
      log.info("activation");

      this.utilisateurService.activation(activation);

    }

       @PostMapping(path = "refresh-token")
    public @ResponseBody Map<String , String> refreshToken(@RequestBody Map<String, String> refreshTokenRequest , HttpServletResponse response){
      log.info("Refresh Token");

       Map<String,String> tokens =  this.jwtService.refreshToken(refreshTokenRequest);

           // Création du cookie ACCESS TOKEN
           Cookie accessTokenCookie = new Cookie(
                   "access_token",
                   tokens.get("bearer") // ton JWT
           );

           accessTokenCookie.setHttpOnly(true);
           accessTokenCookie.setSecure(false); // true en HTTPS
           accessTokenCookie.setPath("/");
           accessTokenCookie.setMaxAge(5 * 60); // 15 minutes

           // Création du cookie REFRESH TOKEN
           Cookie refreshTokenCookie = new Cookie(
                   "refresh_token",
                   tokens.get("refresh") // ton JWT
           );

           refreshTokenCookie.setHttpOnly(true);
           refreshTokenCookie.setSecure(false); // true en HTTPS
           refreshTokenCookie.setPath("/");
           refreshTokenCookie.setMaxAge(15 * 60); // 15 minutes


           response.addCookie(accessTokenCookie);
           response.addCookie(refreshTokenCookie);


           return Map.of("message", "nouveau token generer avec success");


    }


    @PostMapping(path = "modifier-mot-de-passe")
    public void modifierMotDePasse(@RequestBody Map<String, String> activation) {
        this.utilisateurService.modifierMotDePasse(activation);
    }

    @PostMapping(path = "nouveau-mot-de-passe")
    public void nouveauMotDePasse(@RequestBody Map<String, String> activation) {
        this.utilisateurService.nouveauMotDePasse(activation);
    }

//        @PostMapping(path = "modifier-mot-de-passe")
//    public void modifierMotDePasse(@RequestBody Map<String, String> activation){
//      log.info("Modification de mot de passe !!");
//
//      this.utilisateurService.modifierMotDePasse(activation);
//
//    }


          @PostMapping(path = "deconnexion")
    public void deconnexion(@RequestBody Map<String, String> activation){
      log.info("deconnexion");

      this.jwtService.deconnexion();

    }


    @PostMapping(path = "connexion")
    public Map<String , String> connexion(@RequestBody @Valid AuthentificationDTO authentificationDTO, HttpServletResponse response){
        final Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authentificationDTO.username(), authentificationDTO.password())
        );



        if(authenticate.isAuthenticated()){
            Map<String, String> tokens = this.jwtService.generate(authentificationDTO.username());


            // Création du cookie ACCESS TOKEN
            Cookie accessTokenCookie = new Cookie(
                    "access_token",
                    tokens.get("bearer") // ton JWT
            );

            accessTokenCookie.setHttpOnly(true);
            accessTokenCookie.setSecure(false); // true en HTTPS
            accessTokenCookie.setPath("/");
            accessTokenCookie.setMaxAge(5 * 60); // 15 minutes

            // Création du cookie REFRESH TOKEN
            Cookie refreshTokenCookie = new Cookie(
                    "refresh_token",
                    tokens.get("refresh") // ton JWT
            );

            refreshTokenCookie.setHttpOnly(true);
            refreshTokenCookie.setSecure(false); // true en HTTPS
            refreshTokenCookie.setPath("/");
            refreshTokenCookie.setMaxAge(15 * 60); // 15 minutes


            response.addCookie(accessTokenCookie);
            response.addCookie(refreshTokenCookie);



            return Map.of("message", "Connexion réussie");
        }

        return null;

    }


}
