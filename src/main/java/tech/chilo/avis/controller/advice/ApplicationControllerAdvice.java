package tech.chilo.avis.controller.advice;

import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ProblemDetail;
import org.springframework.security.authentication.BadCredentialsException;

import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;


import java.util.Map;

import static org.springframework.http.HttpStatus.FORBIDDEN;
import static org.springframework.http.HttpStatus.UNAUTHORIZED;
@Slf4j
@RestControllerAdvice
public class ApplicationControllerAdvice {

    @ResponseStatus(UNAUTHORIZED)
    @ExceptionHandler(value = Exception.class)
    public Map<String,String> exceptionsHandler(){

        return Map.of("Erreur" ,"description");
    }

 @ResponseStatus(UNAUTHORIZED)
    @ExceptionHandler(value = BadCredentialsException.class)
    public @ResponseBody
 ProblemDetail BadCredentialsException(final BadCredentialsException exception){

        log.error(exception.getMessage(),exception);
     ProblemDetail problemDetail = ProblemDetail
             .forStatusAndDetail(UNAUTHORIZED,"identifiants invalides");
     problemDetail.setProperty("erreur ","nous n'avons pas pue vous identifier");
     return problemDetail;
    }

    @ResponseStatus(FORBIDDEN)
    @ExceptionHandler(value = AuthorizationDeniedException.class)
    public @ResponseBody
 ProblemDetail BadCredentialsException(final AuthorizationDeniedException exception){

        log.error(exception.getMessage(),exception);
     ProblemDetail problemDetail = ProblemDetail
             .forStatusAndDetail(FORBIDDEN,"Vos droits ne vous permettent pas de faire cette action");
     problemDetail.setProperty("erreur ","vous n'avez pas les permissions nécéssaires");
     return problemDetail;
    }




    @ResponseStatus(UNAUTHORIZED)
    @ExceptionHandler(value = {MalformedJwtException.class, SignatureException.class})
    public @ResponseBody
    ProblemDetail BadCredentialsException(final Exception exception){

        log.error(exception.getMessage(),exception);
        return ProblemDetail
                .forStatusAndDetail(UNAUTHORIZED,"Votre Token est invalide");


    }





//@ResponseStatus(UNAUTHORIZED)
//    @ExceptionHandler(value = SignatureException.class)
//    public @ResponseBody
// ProblemDetail SignatureException( SignatureException exception){
//     log.error(exception.getMessage(),exception);
//    ProblemDetail problemDetail =  ProblemDetail
//             .forStatusAndDetail(UNAUTHORIZED,"votre token est invalide");
//    problemDetail.setProperty("erreur ","verifier votre token");
//    return problemDetail;
//
//    }


}
