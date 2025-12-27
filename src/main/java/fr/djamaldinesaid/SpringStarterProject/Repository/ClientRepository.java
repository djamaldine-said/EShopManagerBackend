package fr.djamaldinesaid.SpringStarterProject.Repository;

import fr.djamaldinesaid.SpringStarterProject.Enties.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client,Long> {
}
