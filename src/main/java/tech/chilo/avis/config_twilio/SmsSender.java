package tech.chilo.avis.config_twilio;

import com.twilio.rest.api.v2010.account.Message;
import com.twilio.rest.api.v2010.account.MessageCreator;
import com.twilio.type.PhoneNumber;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tech.chilo.avis.entite.Validation;

@Slf4j
@Service
public class SmsSender {

    private final TwilioConfig twilioConfig;

    public SmsSender(TwilioConfig twilioConfig) {
        this.twilioConfig = twilioConfig;
    }

    public void sendSms(Validation validation) {
        if (isPhoneNumberValid(validation.getUtilisateur().getPhone())){
            PhoneNumber to = new PhoneNumber(validation.getUtilisateur().getPhone());
            PhoneNumber from = new PhoneNumber(twilioConfig.getTrialNumber());

            String message =  String.format("Salut Votre code d' activation est %s ; A Bientot ",
                    validation.getCode());

            MessageCreator creator =  Message.creator(
                    to,
                    from,
                    message
            );
            creator.create();

            log.info("message envoyer !!!!!!");
        }else{
            throw new IllegalArgumentException("phone number ["+validation.getUtilisateur().getPhone()+ " ] is not a valid phone number" );

        }


    }

    private boolean isPhoneNumberValid(String phoneNumber) {
        //TODO: Implement phone number validator
        return true;
    }


}
