package fr.djamaldinesaid.SpringStarterProject.Enties;

import fr.djamaldinesaid.SpringStarterProject.Exceptions.BisnessException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "commande")
public class Commande {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Client client;
    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL)
    private List<LigneCommande> ligneCommandes;



    public void addLigneToCommande(Article article, Integer quantite){
        if (quantite <= 0) {
            throw new BisnessException("le stocke est insuffisant");
        }

        if (article.getStock() < quantite) {
            throw new BisnessException("le stocke est insuffisant");
        }

        LigneCommande ligneCommande = new LigneCommande();
        ligneCommande.setArticle(article);
        ligneCommande.setQuantite(quantite);
        ligneCommande.setCommande(this);
        ligneCommandes.add(ligneCommande);
    }



}
