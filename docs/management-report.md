# Management report — Design et prototype Login

| Étape du tableau | État |
| --- | --- |
| 1. Responsable | Ismail Taissat proposé pour la coordination de cette phase. Attribution à confirmer avec l’équipe. |
| 2. Technologies | Java 21, JavaFX, SQLite via JDBC, Git local, PlantUML et JUnit. |
| 3. Design | Diagrammes de classes et de séquence du login. Neuf classes générées et compilées dans le squelette Java. |
| 4. Développement | Formulaire JavaFX relié au service d’authentification et au DAO SQLite. |
| 5. Tests | Trois tests JUnit réussis. L’essai JavaFX en mode sans écran affiche le succès et le refus. |
| 6. Déploiement | Distribution locale assemblée avec le JAR, ses dépendances et la base de démonstration. |
| 7. JavaDoc | Code commenté et documentation HTML générée après l’assemblage. |

SQLite conserve les comptes dans un fichier de base de données. Le test relit un compte sauvegardé par le DAO dans une nouvelle instance. Les journaux d’exécution sont joints.
