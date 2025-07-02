package tn.esprit.medianet.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Entity
public class Candidat extends User {
        @OneToOne(cascade = CascadeType.ALL)
        private CV cv;


}


