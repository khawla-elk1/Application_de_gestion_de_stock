package ma.projet.dao;

import ma.projet.classes.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Integer> {
    // Basic CRUD methods are inherited
}