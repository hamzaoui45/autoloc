package com.example.autoloc.dto;

public record ClientResponseDto(
        Long idClient,
        String nom,
        String prenom,
        String telephone
) {
}
