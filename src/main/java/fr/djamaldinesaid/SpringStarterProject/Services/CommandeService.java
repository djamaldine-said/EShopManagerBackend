package fr.djamaldinesaid.SpringStarterProject.Services;

import fr.djamaldinesaid.SpringStarterProject.Controllers.dto.CommandeRequestModel;
import fr.djamaldinesaid.SpringStarterProject.Controllers.dto.LigneCommandeRequestModel;
import fr.djamaldinesaid.SpringStarterProject.Enties.Article;
import fr.djamaldinesaid.SpringStarterProject.Enties.Client;
import fr.djamaldinesaid.SpringStarterProject.Enties.Commande;
import fr.djamaldinesaid.SpringStarterProject.Enties.LigneCommande;
import fr.djamaldinesaid.SpringStarterProject.Exceptions.BisnessException;
import fr.djamaldinesaid.SpringStarterProject.Repository.ClientRepository;
import fr.djamaldinesaid.SpringStarterProject.Repository.CommandeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CommandeService {
    @Autowired
    private CommandeRepository commandeRepository;
    @Autowired
    private ClientService clientService;
    @Autowired
    private ArticleService articleService;

    @Transactional
    public void create(CommandeRequestModel commandeRequestModel){
        Commande commande = new Commande();
        Client client = clientService.getClientById(commandeRequestModel.getClientId());
        commande.setClient(client);
        commande.setLigneCommandes(new ArrayList<>());
        commandeRepository.save(commande);
    }

    public  Commande getCommandeById(Long id){
        return commandeRepository.findById(id).orElseThrow(() -> new BisnessException("Commande not found with id : " + id + ""));
    }
    @Transactional
    public void addLigne(Long commandeId, LigneCommandeRequestModel ligneCommandeRequestModel) {


        Article article = articleService.findById(ligneCommandeRequestModel.getArticleId());
        Commande commande = this.getCommandeById(commandeId);
        commande.addLigneToCommande(article, ligneCommandeRequestModel.getQuantite());
        commandeRepository.save(commande);
    }
}
