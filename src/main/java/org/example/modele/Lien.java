package org.example.modele;
import java.time.LocalDateTime;

public class Lien {
    private long id;
    private String code;
    private String urlOriginale;
    private int nbClics;
    private LocalDateTime dateCreation;

    // Constructeur pour créer un nouveau lien
    public Lien(String code, String urlOriginale) {
        this.code = code;
        this.urlOriginale = urlOriginale;
        this.nbClics = 0;
        this.dateCreation = LocalDateTime.now();
    }

    // Pour relire un lien qui existe déjà dans la base
    public Lien(long id, String code, String urlOriginale, int nbClics, LocalDateTime dateCreation) {
        this.id = id;
        this.code = code;
        this.urlOriginale = urlOriginale;
        this.nbClics = 0;
        this.dateCreation = dateCreation;
    }

    public long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getUrlOriginale() {
        return urlOriginale;
    }

    public int getNbClics() {
        return nbClics;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setId(long id) {
        this.id = id;
    }
}
