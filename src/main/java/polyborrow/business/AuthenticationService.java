package polyborrow.business;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import polyborrow.persistence.UserDAO;

/** Vérifie les identifiants à l’aide du DAO et de l’empreinte enregistrée. */
public final class AuthenticationService {
    private final UserDAO users;

    /** Reçoit le DAO utilisé pour rechercher un compte. */
    public AuthenticationService(UserDAO users) {
        this.users = users;
    }

    /** Retourne vrai si l’identifiant et le mot de passe correspondent. */
    public boolean login(String identifier, String password) throws IOException {
        if (identifier.isBlank() || password.isEmpty()) {
            return false;
        }
        var user = users.load(identifier.strip());
        return user.isPresent() && matches(password, user.get().passwordHash());
    }

    private boolean matches(String password, String stored) throws IOException {
        String[] parts = stored.split(":", -1);
        if (parts.length != 2) {
            throw new IOException("Format d’empreinte invalide");
        }
        try {
            var decoder = Base64.getDecoder();
            byte[] salt = decoder.decode(parts[0]);
            byte[] hash = decoder.decode(parts[1]);
            var spec = new PBEKeySpec(password.toCharArray(), salt, 600_000, 256);
            try {
                byte[] candidate = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                        .generateSecret(spec).getEncoded();
                return MessageDigest.isEqual(hash, candidate);
            } finally {
                spec.clearPassword();
            }
        } catch (GeneralSecurityException | IllegalArgumentException e) {
            throw new IOException("Vérification de l’empreinte impossible", e);
        }
    }
}
