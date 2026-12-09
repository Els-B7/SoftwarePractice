// Généré depuis uml/classes-login.puml
package polyborrow.persistence;

import java.sql.Connection;
import java.util.Optional;
import java.nio.file.Path;
import polyborrow.business.User;

public class SQLiteUserDAO extends UserDAO {
    private Path file;
    private Connection connect() { throw new UnsupportedOperationException(); }
    private void initialize() { throw new UnsupportedOperationException(); }
    public SQLiteUserDAO(Path file) { throw new UnsupportedOperationException(); }
    public Optional<User> load(String identifier) { throw new UnsupportedOperationException(); }
    public void save(User user) { throw new UnsupportedOperationException(); }
}
