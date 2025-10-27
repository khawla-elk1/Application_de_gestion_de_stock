package ma.projet.classes;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Assurez-vous d'utiliser java.util.Date et non java.sql.Date
    @Temporal(TemporalType.DATE)
    private Date date;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<LigneCommandeProduit> ligneCommandeProduits;

    // Constructeurs
    public Commande() {}
    public Commande(Date date) {
        this.date = date;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public List<LigneCommandeProduit> getLigneCommandeProduits() { return ligneCommandeProduits; }
    public void setLigneCommandeProduits(List<LigneCommandeProduit> ligneCommandeProduits) { this.ligneCommandeProduits = ligneCommandeProduits; }

    @Override
    public String toString() {
        return "Commande{" + "id=" + id + ", date=" + date + "}";
    }
}