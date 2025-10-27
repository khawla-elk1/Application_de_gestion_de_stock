package ma.projet.classes;

import jakarta.persistence.*;

@Entity
public class LigneCommandeProduit {

    // Utilisation d'une clé primaire simple auto-générée pour simplifier
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int quantite;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "produit_id")
    private Produit produit;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "commande_id")
    private Commande commande;

    // Constructeurs
    public LigneCommandeProduit() {}
    public LigneCommandeProduit(int quantite, Produit produit, Commande commande) {
        this.quantite = quantite;
        this.produit = produit;
        this.commande = commande;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
    public Produit getProduit() { return produit; }
    public void setProduit(Produit produit) { this.produit = produit; }
    public Commande getCommande() { return commande; }
    public void setCommande(Commande commande) { this.commande = commande; }

    @Override
    public String toString() {
        return "LigneCommandeProduit{" + "id=" + id + ", quantite=" + quantite + ", produitRef=" + (produit != null ? produit.getReference() : "N/A") + ", commandeId=" + (commande != null ? commande.getId() : "N/A") + "}";
    }
}