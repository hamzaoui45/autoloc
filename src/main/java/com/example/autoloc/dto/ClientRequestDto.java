package com.example.autoloc.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public record ClientRequestDto(
        @NotBlank(message = "Le nom est obligatoire")
        String nom,
        @NotBlank(message = "Le prenom est obligatoire")
        String prenom,
        @Email(message = "L'email n'est pas valide")
        String email,

        String telephone
) {
}
