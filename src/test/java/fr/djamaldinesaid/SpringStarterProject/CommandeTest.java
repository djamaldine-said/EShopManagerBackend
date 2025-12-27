package fr.djamaldinesaid.SpringStarterProject;

import fr.djamaldinesaid.SpringStarterProject.Enties.Article;
import fr.djamaldinesaid.SpringStarterProject.Enties.Commande;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;

public class CommandeTest {

    private  Article creerArticle(Integer stock, BigDecimal prix){
        Article article = new Article();
        article.setPrix(prix);
        article.setStock(stock);
        return article;
    }

    private Commande creerCommande(){
        Commande commande = new Commande();
        commande.setLigneCommandes(new ArrayList<>());
        return commande;
    }

    @Test
    public  void addLigneToCommandeValidate() {
        Commande commande = creerCommande();
        Article article = creerArticle(10, new BigDecimal("100.00"));
        commande.addLigneToCommande(article, 5);

        Assertions.assertEquals(5, commande.getLigneCommandes().get(0).getQuantite());
        Assertions.assertEquals(article, commande.getLigneCommandes().get(0).getArticle());
        Assertions.assertEquals(commande, commande.getLigneCommandes().get(0).getCommande());
    }
}
