package polyborrow.ui;

import java.io.IOException;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import polyborrow.business.LoginFacade;

/** Lit le formulaire et affiche le résultat renvoyé par la façade. */
public final class LoginController {
    private final LoginFacade facade;

    /** Reçoit la façade du login. */
    public LoginController(LoginFacade facade) {
        this.facade = facade;
    }

    /** Transmet les valeurs du formulaire et met à jour le message. */
    public void login(TextField identifier, PasswordField password, Label result) {
        try {
            boolean valid = facade.login(identifier.getText(), password.getText());
            result.setText(valid ? "Connexion réussie." : "Identifiant ou mot de passe incorrect.");
        } catch (IOException e) {
            result.setText("Accès aux comptes indisponible.");
        } finally {
            password.clear();
        }
    }
}
