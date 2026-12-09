// Généré depuis uml/classes-login.puml
package polyborrow.persistence;

import java.util.Optional;
import polyborrow.business.User;

public abstract class UserDAO {
    public abstract Optional<User> load(String identifier);
    public abstract void save(User user);
}
