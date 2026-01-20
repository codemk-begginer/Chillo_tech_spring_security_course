package tech.chilo.avis.entite;

import jakarta.persistence.*;


@Entity
@Table(name = "avis")
public class Avis {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;
    private String message;
    private String status;
    @ManyToOne
    private Utilisateur utilisateur;

    public Avis() {
    }

    public Avis(int id, String message, String status) {
        this.id = id;
        this.message = message;
        this.status = status;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
