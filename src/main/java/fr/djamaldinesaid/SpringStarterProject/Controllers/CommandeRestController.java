package fr.djamaldinesaid.SpringStarterProject.Controllers;

import fr.djamaldinesaid.SpringStarterProject.Controllers.dto.CommandeRequestModel;
import fr.djamaldinesaid.SpringStarterProject.Controllers.dto.LigneCommandeRequestModel;
import fr.djamaldinesaid.SpringStarterProject.Enties.Commande;
import fr.djamaldinesaid.SpringStarterProject.Enties.LigneCommande;
import fr.djamaldinesaid.SpringStarterProject.Services.CommandeService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Getter
@Setter
@RequestMapping("/commandes")
public class CommandeRestController {
    @Autowired
    private CommandeService commandeService;

    @PostMapping
    public void creerCommande(@RequestBody CommandeRequestModel commandeRequestModel){
            commandeService.create(commandeRequestModel);
    }


    @PostMapping("{id}/ligne")
    public void addligneToCommande(@PathVariable Long commandeId, @RequestBody LigneCommandeRequestModel ligneCommandeRequestModel){
        commandeService.addLigne(commandeId,ligneCommandeRequestModel);
    }

}
