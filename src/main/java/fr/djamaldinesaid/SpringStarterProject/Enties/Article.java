package fr.djamaldinesaid.SpringStarterProject.Enties;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "article")
public class Article {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
     private Long id;
    @Column
     private String libelle;
     @Column
     private String description;
     @Column
     private double poid;
     @Column
     private BigDecimal prix;
     @Column
     private Integer stock;





}
