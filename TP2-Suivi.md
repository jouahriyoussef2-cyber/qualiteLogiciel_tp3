# TP2 Partie 1 - Suivi et preuves

## Contenu préparé
- Tests JUnit 5 des services `DisponibiliteService`, `ReservationService`, `RechercheService` et `NotificationService`.
- Tests de `Demande.datesValides()` dans le package modèle.
- Configuration Maven avec JUnit 5, Surefire et JaCoCo.

## Exécution
Depuis ce dossier (celui qui contient `pom.xml`) :

```bash
mvn clean test
mvn jacoco:report
```

Le rapport JaCoCo est généré dans `target/site/jacoco/index.html`.
Les résultats Surefire sont générés dans `target/surefire-reports/`.

## Tableau comparatif TP1 / TP2

Les pourcentages TP1 ne sont pas présents dans les fichiers fournis. Les valeurs de couverture TP2 ne peuvent pas non plus être déclarées comme mesurées tant que les tests n'ont pas été exécutés dans un environnement Maven. Les cellules restent donc volontairement à compléter à partir des rapports réels.

| Classe analysée | Instructions TP1 | Branches TP1 | Instructions TP2 | Branches TP2 |
|---|---:|---:|---:|---:|
| DisponibiliteService | À relever dans le rapport TP1 | À relever dans le rapport TP1 | À mesurer | À mesurer |
| ReservationService | À relever dans le rapport TP1 | À relever dans le rapport TP1 | À mesurer | À mesurer |
| RechercheService | À relever dans le rapport TP1 | À relever dans le rapport TP1 | À mesurer | À mesurer |
| NotificationService | À relever dans le rapport TP1 | À relever dans le rapport TP1 | À mesurer | À mesurer |
| Demande | Non fourni | Non fourni | À mesurer | À mesurer |

## Observations
- Les tests de capacité invalide couvrent `0`, `-1` et une capacité supérieure à celle de la chambre (`3` pour une capacité de `2`).
- Les dates invalides incluent arrivée égale au départ, arrivée après le départ, arrivée nulle et départ nul.
- Les bornes de séjour sont testées sur une réservation existante du 5 au 10 juin 2027.
- Le cas `reservations == null` est testé.
- Les tests de réservation couvrent le client nul, le refus d'un tiers, la consultation et l'annulation par la réception, les identifiants inexistants et la double annulation.
- Les tests de recherche couvrent le service de disponibilité nul et les conversions de capacité valides et invalides.
- Les tests de notification vérifient le contenu et l'immutabilité de la liste retournée.
- `DemandeTest.java` est placé dans le répertoire correspondant à son package `ma.est.hotelservices.modele`.

## Limite des preuves
Aucun rapport JaCoCo du TP1, fichier `target/surefire-reports/` ni nom d'étudiant n'était inclus dans l'archive reçue. Ils ne sont donc pas fabriqués dans ce dossier.
