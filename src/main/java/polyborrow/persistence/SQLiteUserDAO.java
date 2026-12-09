package polyborrow.persistence;

import java.io.IOException;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Optional;
import polyborrow.business.User;

/** Lit et sauvegarde les comptes SQLite par JDBC. */
public final class SQLiteUserDAO extends UserDAO {
    private final Path file;

    /** Sélectionne la base locale. */
    public SQLiteUserDAO(Path file) {
        this.file = file.toAbsolutePath();
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:" + file);
    }

    private void initialize() throws SQLException {
        try (var connection = connect(); var sql = connection.createStatement()) {
            sql.executeUpdate("CREATE TABLE IF NOT EXISTS users (identifier TEXT PRIMARY KEY, password_hash TEXT NOT NULL)");
        }
    }

    @Override
    public Optional<User> load(String identifier) throws IOException {
        try {
            initialize();
            try (var connection = connect(); var query = connection.prepareStatement(
                    "SELECT password_hash FROM users WHERE identifier = ?")) {
                query.setString(1, identifier);
                try (var rows = query.executeQuery()) {
                    return rows.next() ? Optional.of(new User(identifier, rows.getString(1))) : Optional.empty();
                }
            }
        } catch (SQLException e) {
            throw new IOException("Lecture de la base des comptes impossible", e);
        }
    }

    @Override
    public void save(User user) throws IOException {
        try {
            initialize();
            try (var connection = connect(); var query = connection.prepareStatement(
                    "INSERT INTO users VALUES (?, ?) ON CONFLICT(identifier) DO UPDATE SET password_hash = excluded.password_hash")) {
                query.setString(1, user.identifier());
                query.setString(2, user.passwordHash());
                query.executeUpdate();
            }
        } catch (SQLException e) {
            throw new IOException("Écriture dans la base des comptes impossible", e);
        }
    }
}
