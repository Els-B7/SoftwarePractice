# Management report — Design et prototype Login

Les attributions décrivent le travail à organiser. Les états ci-dessous décrivent le prototype livré.

| Étape du tableau | Responsable désigné | État du livrable |
| --- | --- | --- |
| 1. Responsable | Imade Mouri | Coordination de la phase et rédaction du rapport attribuées à Imade Mouri. Confirmation du groupe attendue. |
| 2. Technologies | Elies Benali | Java 21, JavaFX, SQLite via JDBC, Git local, PlantUML et JUnit. |
| 3. Design | Elies Benali | Diagrammes de classes et de séquence du login. Neuf classes générées et compilées dans le squelette Java. |
| 4. Développement | Mohamed-Ibrahim Benahmida (métier et persistance), Ismail Taissat (JavaFX et intégration au métier) | Formulaire JavaFX relié au service d’authentification et au DAO SQLite. |
| 5. Tests | Ismail Taissat | Trois tests JUnit réussis. L’essai JavaFX en mode sans écran affiche le succès et le refus. |
| 6. Déploiement | Imade Mouri | Distribution locale assemblée avec le JAR, ses dépendances et la base de démonstration. |
| 7. JavaDoc | Mohamed-Ibrahim Benahmida et Ismail Taissat (leurs classes), Imade Mouri (intégration à la livraison) | Code commenté et documentation HTML générée après l’assemblage. |

SQLite conserve les comptes dans un fichier de base de données. Le test relit un compte sauvegardé par le DAO dans une nouvelle instance. Les journaux d’exécution sont joints.

[Répartition détaillée des tâches](../AGENTS.md)

## Vérification de la livraison du 9 décembre 2026

Sur la branche de livraison, les neuf squelettes Java ont été générés et compilés. Les trois tests JUnit ont réussi. L’essai JavaFX en mode sans écran a confirmé les messages de succès et de refus, y compris avec le JAR de la distribution. La distribution a été assemblée et la JavaDoc générée. Un contrôle a confirmé la suppression d’une ancienne page lors de sa régénération. La fenêtre n’a pas été vérifiée sur un écran graphique pendant cette vérification.

À cette date, les branches des membres pointaient sur le même commit que main et aucune pull request n’était ouverte. Les contributions individuelles et la validation de la répartition restent à confirmer par le groupe.
