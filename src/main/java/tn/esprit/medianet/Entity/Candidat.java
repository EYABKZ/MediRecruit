package tn.esprit.medianet.Entity;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Entity
public class Candidat extends User {
        @OneToOne(cascade = CascadeType.ALL)
        private CV cv;
    }


