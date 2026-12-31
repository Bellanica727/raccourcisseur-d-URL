package org.example;


import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import org.example.bd.BaseDeDonnees;
import org.example.controleur.LienControleur;
import org.example.dao.LienDao;
import org.example.service.LienService;

import java.net.InetSocketAddress;

public class Main {
    static void main(String[] args) throws Exception{
        // Création des couches, de la base jusqu'au contrôleur
        BaseDeDonnees bd = new BaseDeDonnees();
        LienDao dao = new LienDao(bd);
        LienService service = new LienService(dao);
        LienControleur controleur = new LienControleur(service);

        // Démarrage du serveur sur le port 8000
        HttpServer serveur = HttpServer.create(new InetSocketAddress(8000), 0);
        serveur.createContext("/", controleur);
        serveur.start();

        System.out.println("Serveur démarré : http://localhost:8000");
    }
}
