package org.example.controleur;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import org.example.dto.CreationDeLien;
import org.example.exception.LienIntrouvableException;
import org.example.modele.Lien;
import org.example.service.LienService;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;

// Reçoit les requêtes HTTP, appelle le service et renvoie la réponse
public class LienControleur implements HttpHandler {

    private final LienService service;
    private final ObjectMapper mapper = new ObjectMapper();

    public LienControleur(LienService service) {
        this.service = service;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String methode = exchange.getRequestMethod();
        String chemin = exchange.getRequestURI().getPath();

        try {
            if (chemin.equals("/liens")) {
                if (!methode.equals("POST")) {
                    erreur(exchange, 405, "Méthode non permise");
                    return;
                }
                CreationDeLien dto = mapper.readValue(exchange.getRequestBody(), CreationDeLien.class);
                Lien lien = service.creer(dto == null ? null : dto.getUrl());
                envoyerJson(exchange, 201, Map.of("code", lien.getCode(), "lienCourt", "http://localhost:8000/" + lien.getCode()));
            } else if (!methode.equals("GET")) {
                erreur(exchange, 405, "Méthode non permise");

            } else if (chemin.startsWith("/liens/")) {
                // Statistiques
                String code = chemin.substring("/liens/".length());
                envoyerJson(exchange, 200, service.statistiques(code));

            } else {
                Lien lien = service.redirriger(chemin.substring(1));
                exchange.getResponseHeaders().set("Location", lien.getUrlOriginale());
                exchange.sendResponseHeaders(302, -1);
            }

        } catch (JacksonException e) {
            erreur(exchange, 400, "JSON invalide");

        } catch (IllegalArgumentException e) {
            erreur(exchange, 400, e.getMessage());

        } catch (LienIntrouvableException e) {
            erreur(exchange, 404, e.getMessage());

        } catch (Exception e) {
            e.printStackTrace();
            erreur(exchange, 500, "Erreur interne");

        } finally {
            exchange.close();
        }
    }

    private void envoyerJson(HttpExchange exchange, int statut, Object objet) throws IOException {
        byte[] reponse = mapper.writeValueAsBytes(objet);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        exchange.sendResponseHeaders(statut, reponse.length);
        exchange.getResponseBody().write(reponse);
    }

    private void erreur(HttpExchange exchange, int statut, String message) throws IOException {
        envoyerJson(exchange, statut, Map.of("erreur", message));
    }
}
