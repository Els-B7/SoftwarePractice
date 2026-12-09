package polyborrow.persistence;

import java.nio.file.Path;

/** Factory concrète qui fournit le DAO SQLite. */
final class SQLiteFactory extends AbstractFactory {
    private final UserDAO users;

    SQLiteFactory(Path path) {
        users = new SQLiteUserDAO(path);
    }

    @Override
    public UserDAO createUserDAO() {
        return users;
    }
}
