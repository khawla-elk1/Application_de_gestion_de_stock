package ma.projet.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import ma.projet.classes.Categorie;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Import nécessaire

import java.util.Date;
import java.util.List;

@Service
public class ProduitService extends AbstractService<Produit> {

    // --- Fonctionnalités Spécifiques Demandées ---

    /**
     * Affiche la liste des produits par catégorie (en utilisant l'objet Categorie).
     */
    public List<Produit> findByCategorie(Categorie categorie) {
        EntityManager em = getEntityManager();
        // Suppression du try/finally avec em.close()
        Query query = em.createQuery("SELECT p FROM Produit p WHERE p.categorie = :cat", Produit.class);
        query.setParameter("cat", categorie);
        return query.getResultList();
    }

    /**
     * Affiche la liste des produits par l'ID de la catégorie.
     */
    public List<Produit> findProduitsByCategorie(int categorieId) {
        EntityManager em = getEntityManager();
        // Suppression du try/finally avec em.close()
        Query query = em.createQuery("SELECT p FROM Produit p WHERE p.categorie.id = :catId", Produit.class);
        query.setParameter("catId", categorieId);
        return query.getResultList();
    }

    /**
     * Affiche les produits commandés entre deux dates.
     */
    public List<Produit> findProduitsCommandesBetweenDates(Date dateDebut, Date dateFin) {
        EntityManager em = getEntityManager();
        // Suppression du try/finally avec em.close()
        Query query = em.createQuery("SELECT DISTINCT lcp.produit FROM LigneCommandeProduit lcp " +
                "WHERE lcp.commande.date BETWEEN :d1 AND :d2", Produit.class);
        query.setParameter("d1", dateDebut);
        query.setParameter("d2", dateFin);
        return query.getResultList();
    }

    /**
     * Affiche les produits commandés dans une commande donnée.
     * Cette méthode ne modifie pas la BDD, mais gère l'affichage.
     * Bien qu'elle soit en lecture seule, elle est maintenue hors d'une transaction explicite.
     */
    public void displayProduitsByCommande(int commandeId) {
        EntityManager em = getEntityManager();
        try {
            // Requête pour récupérer les lignes de commande avec les détails Produit et Commande
            // Pas besoin de transaction car c'est une lecture
            Query query = em.createQuery("SELECT l FROM LigneCommandeProduit l JOIN FETCH l.produit p JOIN FETCH l.commande c WHERE c.id = :id", LigneCommandeProduit.class);
            query.setParameter("id", commandeId);
            List<LigneCommandeProduit> lignes = query.getResultList();

            if (lignes.isEmpty()) {
                System.out.println("Aucune ligne trouvée pour la commande ID : " + commandeId);
                return;
            }

            // Affichage selon le format demandé (Formatage de la date)
            LigneCommandeProduit premiereLigne = lignes.get(0);
            String dateString = new java.text.SimpleDateFormat("dd MMMM yyyy").format(premiereLigne.getCommande().getDate());

            System.out.println("\nCommande : " + premiereLigne.getCommande().getId() + "     Date : " + dateString);
            System.out.println("Liste des produits :");
            System.out.printf("%-12s %-8s %s\n", "Référence", "Prix", "Quantité");
            System.out.println("------------------------------------");

            for (LigneCommandeProduit ligne : lignes) {
                System.out.printf("%-12s %-8.2f %d\n",
                        ligne.getProduit().getReference(),
                        ligne.getProduit().getPrix(),
                        ligne.getQuantite());
            }
            System.out.println("------------------------------------");

        } catch (Exception e) {
            // Affichage de l'exception si le code plante
            e.printStackTrace();
        }
        // Suppression du finally { em.close(); }
    }

    /**
     * Affiche la liste des produits dont le prix est supérieur à un seuil (Requête Nommée).
     */
    public List<Produit> findByPrixSuperieur(float prixMin) {
        EntityManager em = getEntityManager();
        // Suppression du try/finally avec em.close()
        Query query = em.createNamedQuery("Produit.findByPrixSuperieur", Produit.class);
        query.setParameter("prixMin", prixMin);
        return query.getResultList();
    }

    // ====================================================================
    // Implémentation de la méthode abstraite de AbstractService<T>
    // ====================================================================

    /**
     * Implémentation nécessaire pour que la classe soit concrète.
     * Retourne l'ID de l'entité Produit.
     */
    @Override
    protected Object getEntityId(Produit entity) {
        return entity.getId();
    }
}