package fr.djamaldinesaid.SpringStarterProject.Repository;

import fr.djamaldinesaid.SpringStarterProject.Enties.Commande;
import org.springframework.data.repository.CrudRepository;

public interface CommandeRepository extends CrudRepository<Commande,Long> {
}
