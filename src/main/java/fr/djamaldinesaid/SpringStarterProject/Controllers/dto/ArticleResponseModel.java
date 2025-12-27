package fr.djamaldinesaid.SpringStarterProject.Controllers.dto;

import jakarta.persistence.Column;

import java.math.BigDecimal;

public record ArticleResponseModel (
        Long id,

        String libelle,

        String description,

        double poid,

        BigDecimal prix
){}
