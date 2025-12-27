package fr.djamaldinesaid.SpringStarterProject.Enties;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "client")
@Getter
@Setter
public class Client {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 100,nullable = false)
    private String nom;
    @Column(length = 100,nullable = false)
    private String prenom;
    @Column (unique = true)
    private String email;
    @Column(nullable = false)
    private String Adresse;
    @Column
    private boolean isVIP;
}
