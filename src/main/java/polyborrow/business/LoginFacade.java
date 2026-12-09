package polyborrow.business;

import java.io.IOException;

/** Point d’entrée du login pour l’interface. */
public final class LoginFacade {
    private final AuthenticationService authentication;

    /** Reçoit le service auquel le login est délégué. */
    public LoginFacade(AuthenticationService authentication) {
        this.authentication = authentication;
    }

    /** Délègue la vérification des identifiants. */
    public boolean login(String identifier, String password) throws IOException {
        return authentication.login(identifier, password);
    }
}
