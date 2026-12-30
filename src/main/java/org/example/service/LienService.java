package org.example.service;

import org.example.dao.LienDao;
import org.example.exception.LienIntrouvableException;
import org.example.modele.Lien;

import java.security.SecureRandom;

public class LienService {
    private final LienDao dao;
    private static final String CARACTERES = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private final SecureRandom random = new SecureRandom();


    // Injection on reçoit le DAO, on ne la crée pas
    public LienService(LienDao dao) {
        this.dao = dao;
    }

    // Valide l'URL, génère un ocde unique et enregistre le nouveau lien
    public Lien creer(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("L'URL est obligatoire");
        }
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            throw new IllegalArgumentException("L'URL doit commencer par http:// ou par https://");
        }
        if (url.length() > 2048) {
            throw new IllegalArgumentException("L'URL est trop longue");
        }
        String code = genererCode();
        Lien lien = new Lien(code, url);
        return dao.inserer(lien);
    }

    // Génère un code aléatoire de 6 caractères et enregistre le nouveau lien
    private String genererCode() {
        String code;

        do {
            StringBuilder sb = new StringBuilder();
            // Choisir 6 caractères au hasard
            for (int i = 0; i < 6; i++) {
                sb.append(CARACTERES.charAt(random.nextInt(CARACTERES.length())));
            }
            code = sb.toString();
        } while (dao.trouverParCode(code).isPresent());

        return code;
    }

    // Retrouve le lien à partir de son code et compte un clic
    public Lien redirriger(String code) {
        Lien lien = statistiques(code);
        dao.incrementerClics(code);
        return lien;
    }

    // Retourne le lien sans compter de clic. Lance l'exception si le code n'existe pas
    public Lien statistiques(String code) {
        return dao.trouverParCode(code)
                .orElseThrow(() -> new LienIntrouvableException("Code introuvable : " + code));
    }





}
