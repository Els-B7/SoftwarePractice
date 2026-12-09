# Cahier des charges — Design et prototype Login

1. **Responsable.** Imade Mouri, responsable principal désigné. La répartition attend la confirmation du groupe.
2. **Technologies.** Elies Benali. Java 21, JavaFX, SQLite via JDBC, Git local, PlantUML avec génération du squelette Java et JUnit. SQLite est retenu pour la démonstration en l’absence de choix de groupe confirmé. L’exemple DiceGame du cours illustre le découplage du stockage par abstraction.
3. **Design.** Elies Benali. Diagramme de classes des trois couches et diagramme de séquence limité au login. Générer et compiler les déclarations Java du diagramme de classes. La façade, le DAO, l’Abstract Factory et son Singleton sont les quatre patterns retenus.
4. **Développement.** Mohamed-Ibrahim Benahmida pour le métier et la persistance, Ismail Taissat pour JavaFX et son intégration. Implémenter le formulaire JavaFX, la vérification des identifiants et le DAO SQLite. Le stockage contient des empreintes salées.
5. **Tests.** Ismail Taissat. Vérifier avec JUnit la connexion valide, le mauvais mot de passe et l’utilisateur inconnu. Vérifier également le formulaire JavaFX.
6. **Déploiement.** Imade Mouri. Assembler une distribution locale exécutable avec la base de démonstration et les bibliothèques nécessaires. Vérifier le lancement à partir de cette distribution.
7. **JavaDoc.** Mohamed-Ibrahim Benahmida et Ismail Taissat pour leurs classes respectives. Imade Mouri intègre la documentation à la livraison. Commenter les responsabilités et les opérations publiques, puis générer la documentation HTML.

La phase se limite au login. Le modèle du domaine est un livrable distinct.

La répartition détaillée figure dans [AGENTS.md](../AGENTS.md).
