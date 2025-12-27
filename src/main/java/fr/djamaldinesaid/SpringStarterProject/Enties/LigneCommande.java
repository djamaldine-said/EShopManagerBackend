package fr.djamaldinesaid.SpringStarterProject.Enties;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "ligne_commande")
@Getter
@Setter
public class LigneCommande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Integer quantite;
    @ManyToOne
    private Article article;
    @ManyToOne
    private Commande commande;
    @Column(name = "prix_unitaire", nullable = false)
    private BigDecimal prixUnitaire;
}
