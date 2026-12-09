package polyborrow;

import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import polyborrow.ui.LoginFrame;

/** Lance une fenêtre JavaFX de test et déclenche son bouton Login. */
public final class LoginFrameSmoke {
    public static void main(String[] args) throws Exception {
        var test = new FutureTask<Void>(() -> {
            Stage stage = new Stage();
            try {
                new LoginFrame().start(stage);
                var scene = stage.getScene();
                var identifier = (TextField) scene.lookup("#identifier");
                var password = (PasswordField) scene.lookup("#password");
                var button = (Button) scene.lookup("#login");
                var result = (Label) scene.lookup("#result");
                identifier.setText("demo");
                password.setText("Demo-PolyBorrow-21");
                button.fire();
                if (!result.getText().equals("Connexion réussie.")) {
                    throw new AssertionError(result.getText());
                }
                password.setText("incorrect");
                button.fire();
                if (!result.getText().equals("Identifiant ou mot de passe incorrect.")
                        || !password.getText().isEmpty()) {
                    throw new AssertionError(result.getText());
                }
                System.out.println("JavaFX : succès et refus affichés après activation de Login.");
                return null;
            } finally {
                stage.close();
            }
        });
        Platform.startup(test);
        try {
            test.get(30, TimeUnit.SECONDS);
        } finally {
            Platform.exit();
        }
    }
}
