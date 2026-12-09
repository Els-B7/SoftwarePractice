# Conception du login

Elies Benali est désigné pour la conception et la vérification de la cohérence entre les diagrammes et le code Java. La répartition attend la confirmation du groupe.

L’utilisateur saisit son identifiant et son mot de passe. Le formulaire appelle la façade et affiche un succès, un refus générique ou un message si le stockage des comptes est inaccessible.

| Couche | Rôle |
| --- | --- |
| UI | `LoginFrame` affiche le formulaire. `LoginController` lit les champs, appelle la façade et affiche le résultat. |
| Métier | `LoginFacade` délègue. `AuthenticationService` recherche le compte et compare l’empreinte. `User` représente le compte. |
| Persistance | `UserDAO` définit le chargement et la sauvegarde. `SQLiteUserDAO` lit et écrit la base SQLite via JDBC. |

## Quatre patterns

- **Facade** · L’interface appelle une seule opération métier de connexion.
- **DAO** · Le service utilise le contrat `UserDAO`, indépendant de SQLite.
- **Abstract Factory** · La factory concrète choisit le DAO SQLite. `LoginFrame.start` assemble les couches au démarrage.
- **Singleton** · `AbstractFactory.getFactory()` retourne la même instance pendant toute l’exécution.

## Choix de persistance

Le support **SEP. Étude de cas**, exemple DiceGame, montre les opérations de chargement et de sauvegarde avec des variantes fichier et JDBC, ainsi que l’abstraction de la persistance. SQLite fournit une base locale sans serveur, accessible via JDBC. La seule table contient un identifiant et une empreinte PBKDF2-HMAC-SHA256 avec son sel. La base se relit entre deux exécutions. La sauvegarde du DAO est utilisée dans les tests pour préparer les comptes et vérifier leur relecture.

Les diagrammes présentent les classes du projet et le parcours de connexion. Les classes de la bibliothèque JavaFX, de cryptographie et d’entrée-sortie restent des types ou des détails internes.
