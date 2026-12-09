package polyborrow.persistence;

import java.io.IOException;
import java.util.Optional;
import polyborrow.business.User;

/** Accès aux utilisateurs, indépendant du support de stockage. */
public abstract class UserDAO {
    /** Recherche un utilisateur par identifiant. */
    public abstract Optional<User> load(String identifier) throws IOException;

    /** Ajoute ou remplace un utilisateur. */
    public abstract void save(User user) throws IOException;
}
