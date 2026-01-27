package tech.chilo.avis.dto;

import jakarta.validation.constraints.NotBlank;

public record USerRegistrationDto(

        @NotBlank
        String phone

) {
}
