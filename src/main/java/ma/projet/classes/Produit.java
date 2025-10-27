package ma.projet.classes;



import jakarta.persistence.*;
import java.util.List;

@Entity
@NamedQuery(name = "Produit.findByPrixSuperieur",
        query = "SELECT p FROM Produit p WHERE p.prix > :prixMin")
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String reference;
    private float prix;

    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private Categorie categorie;

    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<LigneCommandeProduit> ligneCommandeProduits;

    // Constructeurs, Getters et Setters
    public Produit() {}
    public Produit(String reference, float prix, Categorie categorie) {
        this.reference = reference;
        this.prix = prix;
        this.categorie = categorie;
    }
    // ... (omission des autres getters/setters pour la concision)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    public float getPrix() { return prix; }
    public void setPrix(float prix) { this.prix = prix; }
    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }
    public List<LigneCommandeProduit> getLigneCommandeProduits() { return ligneCommandeProduits; }
    public void setLigneCommandeProduits(List<LigneCommandeProduit> ligneCommandeProduits) { this.ligneCommandeProduits = ligneCommandeProduits; }

    @Override
    public String toString() {
        return "Produit{" + "id=" + id + ", reference='" + reference + "', prix=" + prix + ", categorie=" + (categorie != null ? categorie.getLibelle() : "N/A") + "}";
    }
}
