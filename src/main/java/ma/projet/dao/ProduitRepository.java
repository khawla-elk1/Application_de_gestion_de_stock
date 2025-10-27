package ma.projet.dao;


import ma.projet.classes.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Integer> {

    // Spring Data JPA Query Method (Functionality 3a simplified)
    List<Produit> findByCategorieId(int categorieId);

    // Named Query implementation is still supported, defined in Produit.java
    List<Produit> findByPrixSuperieur(@Param("prixMin") float prixMin);
}
