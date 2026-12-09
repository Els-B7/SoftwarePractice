package polyborrow;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import polyborrow.business.AuthenticationService;
import polyborrow.business.User;
import polyborrow.persistence.SQLiteUserDAO;
import static org.junit.jupiter.api.Assertions.*;

class AuthenticationServiceTest {
    @TempDir Path temp;
    private AuthenticationService service;

    @BeforeEach
    void prepare() throws Exception {
        Path file = temp.resolve("accounts.db");
        var dao = new SQLiteUserDAO(file);
        String hash = new SQLiteUserDAO(Path.of("data/users.db")).load("demo")
                .orElseThrow().passwordHash();
        dao.save(new User("test", hash));
        assertEquals(new User("test", hash), new SQLiteUserDAO(file).load("test").orElseThrow());
        assertFalse(new String(Files.readAllBytes(file), java.nio.charset.StandardCharsets.ISO_8859_1).contains("Demo-PolyBorrow-21"));
        service = new AuthenticationService(new SQLiteUserDAO(file));
    }

    @Test void loginValide() throws Exception {
        assertTrue(service.login("test", "Demo-PolyBorrow-21"));
    }

    @Test void mauvaisMotDePasse() throws Exception {
        assertFalse(service.login("test", "incorrect"));
    }

    @Test void utilisateurInexistant() throws Exception {
        assertFalse(service.login("absent", "Demo-PolyBorrow-21"));
    }
}
