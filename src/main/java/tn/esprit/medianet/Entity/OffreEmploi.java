package tn.esprit.medianet.Entity;

import jakarta.persistence.*;

@Entity
public class OffreEmploi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idOffreEmploi;
    private String titre;

    public Long getIdOffreEmploi() {
        return idOffreEmploi;
    }

    public void setIdOffreEmploi(Long idOffreEmploi) {
        this.idOffreEmploi = idOffreEmploi;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Recruteur getRecruteur() {
        return recruteur;
    }

    public void setRecruteur(Recruteur recruteur) {
        this.recruteur = recruteur;
    }

    private String description;

    @ManyToOne
    private Recruteur recruteur;
}
