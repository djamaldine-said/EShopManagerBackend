package fr.djamaldinesaid.SpringStarterProject.Services;

import fr.djamaldinesaid.SpringStarterProject.Enties.Client;
import fr.djamaldinesaid.SpringStarterProject.Exceptions.BisnessException;
import fr.djamaldinesaid.SpringStarterProject.Repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;


    public List<Client> findAll(){
        return clientRepository.findAll();
    }
    public Client getClientById(Long id){
        return clientRepository.findById(id).orElseThrow(() -> new BisnessException("Client not found with id : " + id + ""));
    }
    public void saveClient(Client client){
        clientRepository.save(client);
    }
}
