# Raccourcisseur d'URL
**Auteur :** Besar Sertolli

API REST en Java qui transforme une longue URL en lien court, redirige vers l'adresse d'origine et compte les clics.

Développée sans framework web, avec une architecture en couches.


## Technologies
- Java 25 et `HttpServer`
- Jackson (JSON)
- JDBC, H2 et HikariCP
- Maven et JUnit 5

## Architecture
`Contrôleur → Service → DAO → H2`

## Lancer le projet
1. Cloner le dépôt et l'ouvrir dans IntelliJ.
2. Exécuter `Main`.
3. Le serveur démarre sur `http://localhost:8000`.

## Routes
| Méthode | Route | Description | Succès |
|---|---|---|---|
| POST | `/liens` | Crée un lien court | 201 |
| GET | `/{code}` | Redirige vers l'URL d'origine | 302 |
| GET | `/liens/{code}` | Affiche les statistiques | 200 |

**Erreurs :** 400 (demande invalide), 404 (code introuvable), 405 (méthode non permise), 500 (erreur interne).

## Exemple
`POST /liens`
```json
{ "url": "https://github.com" }
```
Réponse (le code est généré au hasard) :
```json
{ "code": "aB3xK9", "lienCourt": "http://localhost:8000/aB3xK9" }
```

## Tests
Exécuter `LienServiceTest` dans IntelliJ. Les tests utilisent une base H2 en mémoire.

## Diagrammes de séquence

### Création d'un lien court
![Création d'un lien court](DiagrammesDesSequences/CreationLienCourt.png)

### Redirection et comptage des clics
![Redirection et comptage des clics](DiagrammesDesSequences/RedirectionEtComptagedesClics.png)