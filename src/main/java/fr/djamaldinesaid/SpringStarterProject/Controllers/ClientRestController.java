package fr.djamaldinesaid.SpringStarterProject.Controllers;

import fr.djamaldinesaid.SpringStarterProject.Controllers.dto.ArticleResponseModel;
import fr.djamaldinesaid.SpringStarterProject.Controllers.dto.ClienResponseModel;
import fr.djamaldinesaid.SpringStarterProject.Enties.Article;
import fr.djamaldinesaid.SpringStarterProject.Enties.Client;
import fr.djamaldinesaid.SpringStarterProject.Services.ClientService;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/clients")
@Getter
@Setter
public class ClientRestController {
    @Autowired
    private ClientService clientService;

    public  List<ClienResponseModel> getClients() {
        List<Client> clients = clientService.findAll();

        List<ClienResponseModel> clienResponseModels = new ArrayList<>();
        for (Client client : clients) {
            ClienResponseModel clienResponseModel = new ClienResponseModel(client.getId(), client.getNom(), client.getPrenom(), client.getAdresse(), client.getEmail());
            clients.add(client);
        }
        return clienResponseModels;
    }

    @GetMapping("{id}")
    public ClienResponseModel getClientById(@PathVariable Long id){
        return new ClienResponseModel(clientService.getClientById(id).getId(), clientService.getClientById(id).getNom(), clientService.getClientById(id).getPrenom(), clientService.getClientById(id).getAdresse(), clientService.getClientById(id).getEmail());
    }
}
