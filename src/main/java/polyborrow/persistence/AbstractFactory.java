package polyborrow.persistence;

import java.nio.file.Path;

/** Point d’accès unique à la factory de persistance du prototype. */
public abstract class AbstractFactory {
    private static final AbstractFactory INSTANCE = new SQLiteFactory(
            Path.of(System.getProperty("polyborrow.users", "data/users.db")));

    /** Retourne l’unique factory configurée pour l’application. */
    public static AbstractFactory getFactory() {
        return INSTANCE;
    }

    /** Fournit le DAO des utilisateurs. */
    public abstract UserDAO createUserDAO();
}
