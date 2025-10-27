package ma.projet.dao;

import ma.projet.classes.LigneCommandeProduit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface LigneCommandeProduitRepository extends JpaRepository<LigneCommandeProduit, Integer> {

    // JPQL for functionality 3b
    @Query("SELECT DISTINCT lcp.produit FROM LigneCommandeProduit lcp " +
            "WHERE lcp.commande.date BETWEEN :dateDebut AND :dateFin")
    List<ma.projet.classes.Produit> findProduitsCommandesBetweenDates(@Param("dateDebut") Date dateDebut, @Param("dateFin") Date dateFin);

    // JPQL for functionality 3c
    List<LigneCommandeProduit> findByCommandeId(int commandeId);
}