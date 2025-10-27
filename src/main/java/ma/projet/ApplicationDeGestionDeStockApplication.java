package ma.projet; // AJOUTER LE PACKAGE ICI

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan; // Import nécessaire

import java.util.Calendar;
import java.util.Date;
import java.util.List;

// @SpringBootApplication inclut @ComponentScan par défaut.
// Cependant, si les sous-packages ne sont pas scannés, nous ajoutons l'annotation
// avec un basePackages pour s'assurer qu'elle trouve les Repositories et Services.
@SpringBootApplication
class ApplicationDeGestionDeStockApplication implements CommandLineRunner {

    @Autowired private ProduitService produitService;
    @Autowired private CategorieService categorieService;
    @Autowired private CommandeService commandeService;
    @Autowired private LigneCommandeService ligneCommandeService;

    public static void main(String[] args) {
        SpringApplication.run(ApplicationDeGestionDeStockApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // ... (Le reste du code de test est correct, pas besoin de le répéter)
        System.out.println("--- Démarrage des Tests Spring Data JPA ---");

        // ------------------------------------------
        // 1. Initialisation des données
        // ------------------------------------------

        // Catégories
        Categorie catInfo = categorieService.create(new Categorie("INFO", "Informatique"));
        Categorie catTel = categorieService.create(new Categorie("TEL", "Téléphonie"));

        // Produits
        Produit p1 = produitService.create(new Produit("ES12", 120.00f, catInfo));
        Produit p2 = produitService.create(new Produit("ZR85", 100.00f, catInfo));
        Produit p3 = produitService.create(new Produit("EE85", 200.00f, catInfo));
        Produit p4 = produitService.create(new Produit("SAM01", 99.00f, catTel));

        // Commandes (14 Mars 2013 et 25 Mars 2013)
        Calendar cal = Calendar.getInstance();
        cal.set(2013, Calendar.MARCH, 14); Date date1 = cal.getTime();
        cal.set(2013, Calendar.MARCH, 25); Date date2 = cal.getTime();

        Commande c1 = commandeService.create(new Commande(date1)); // Commande principale pour l'affichage
        Commande c2 = commandeService.create(new Commande(date2));

        // Lignes de Commande
        ligneCommandeService.create(new LigneCommandeProduit(7, p1, c1));
        ligneCommandeService.create(new LigneCommandeProduit(14, p2, c1));
        ligneCommandeService.create(new LigneCommandeProduit(5, p3, c1));
        ligneCommandeService.create(new LigneCommandeProduit(1, p4, c2));

        // ------------------------------------------
        // 2. Tests des fonctionnalités spécifiques
        // ------------------------------------------

        // a) Afficher la liste des produits par catégorie
        System.out.println("\n--- a) Produits par Catégorie (Informatique) ---");
        List<Produit> produitsInfo = produitService.findProduitsByCategorie(catInfo.getId());
        produitsInfo.forEach(p -> System.out.println(p));

        // b) Afficher les produits commandés entre deux dates (du 10 au 30 Mars 2013)
        System.out.println("\n--- b) Produits commandés entre le 10 Mars et le 30 Mars 2013 ---");
        cal.set(2013, Calendar.MARCH, 10); Date dMin = cal.getTime();
        cal.set(2013, Calendar.MARCH, 30); Date dMax = cal.getTime();
        List<Produit> produitsDates = produitService.findProduitsCommandesBetweenDates(dMin, dMax);
        produitsDates.forEach(p -> System.out.println(p.getReference()));

        // c) Afficher les produits commandés dans une commande donnée (Format attendu)
        System.out.println("\n--- c) Produits d'une commande donnée (ID " + c1.getId() + ") ---");
        produitService.displayProduitsByCommande(c1.getId());

        // d) Afficher la liste des produits dont le prix est supérieur à 100 DH (Req. Nommée)
        System.out.println("\n--- d) Produits dont le prix est supérieur à 100 DH (Req. Nommée) ---");
        List<Produit> produitsChers = produitService.findByPrixSuperieur(100.00f);
        produitsChers.forEach(p -> System.out.println(p));
    }
}