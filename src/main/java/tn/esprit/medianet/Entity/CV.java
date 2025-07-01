package tn.esprit.medianet.Entity;

import jakarta.persistence.*;

import java.util.List;
@Entity
public class CV {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCV;
    private String cheminFichier;

    @ElementCollection
    private List<String> competences;

    public Long getIdCV() {
        return idCV;
    }

    public void setIdCV(Long idCV) {
        this.idCV = idCV;
    }

    public String getCheminFichier() {
        return cheminFichier;
    }

    public void setCheminFichier(String cheminFichier) {
        this.cheminFichier = cheminFichier;
    }

    public List<String> getCompetences() {
        return competences;
    }

    public void setCompetences(List<String> competences) {
        this.competences = competences;
    }

    public List<String> getLangues() {
        return langues;
    }

    public void setLangues(List<String> langues) {
        this.langues = langues;
    }

    public List<Diplome> getDiplomes() {
        return diplomes;
    }

    public void setDiplomes(List<Diplome> diplomes) {
        this.diplomes = diplomes;
    }

    public List<Experience> getExperiences() {
        return experiences;
    }

    public void setExperiences(List<Experience> experiences) {
        this.experiences = experiences;
    }

    @ElementCollection
    private List<String> langues;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Diplome> diplomes;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Experience> experiences;
}


