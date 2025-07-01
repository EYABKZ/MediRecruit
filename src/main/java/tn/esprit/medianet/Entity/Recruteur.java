package tn.esprit.medianet.Entity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.List;
@Entity
public class Recruteur extends User {

        @OneToMany(mappedBy = "recruteur", cascade = CascadeType.ALL)
        private List<OffreEmploi> offres;

    public List<OffreEmploi> getOffres() {
        return offres;
    }

    public void setOffres(List<OffreEmploi> offres) {
        this.offres = offres;
    }
}

