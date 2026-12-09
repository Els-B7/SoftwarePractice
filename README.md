# PolyBorrow — Prototype Login

Prototype JavaFX pour Linux x86-64. Prérequis : JDK 21, interface graphique pour l’usage normal et curl. Python 3 sert à générer le squelette. Les bibliothèques versionnées se téléchargent au premier lancement de chaque commande qui en a besoin.

```bash
./prototype.sh skeleton  # produit et compile le squelette UML
./prototype.sh run       # compile et ouvre la fenêtre
./prototype.sh test      # compile et exécute les trois tests JUnit
./prototype.sh smoke     # vérifie le formulaire JavaFX en mode sans écran
./prototype.sh deploy    # assemble la distribution locale
./prototype.sh javadoc   # génère docs/javadoc/index.html
```

Compte de démonstration **demo**, mot de passe **Demo-PolyBorrow-21**. Le fichier `data/users.db` contient son empreinte salée, et ces identifiants sont destinés à la démonstration locale.

- `uml/` contient les deux diagrammes PlantUML, avec leurs exports SVG, PNG et PDF.
- [AGENTS.md](AGENTS.md) présente la répartition des responsabilités, à confirmer par le groupe.
- `docs/` contient les rapports, les résultats JUnit et la Javadoc HTML.
- `src/` contient les sources Java et les vérifications.

La distribution livrée dans `dist/` est prête à être lancée avec `./dist/lancer.sh` (Linux x86-64, JDK 21 et environnement graphique). Ses bibliothèques sont incluses. Le squelette généré est dans `generated/java/`. Le code implémenté est dans `src/main/java/`. Le cahier des charges suit l’ordre du tableau du professeur dans `docs/cahier-des-charges.md`.

L’historique Git du prototype est livré dans `PolyBorrow_Login.bundle`. Pour le récupérer, utilise `git clone PolyBorrow_Login.bundle PolyBorrow_Login_Git`.
