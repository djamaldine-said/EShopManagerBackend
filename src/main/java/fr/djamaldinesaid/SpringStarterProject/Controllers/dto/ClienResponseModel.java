package fr.djamaldinesaid.SpringStarterProject.Controllers.dto;

import jakarta.persistence.Column;

public record ClienResponseModel(
         Long id,
         String nom,

         String prenom,
         String email,

         String Adresse
) {
}
