package polyborrow.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import polyborrow.business.AuthenticationService;
import polyborrow.business.LoginFacade;
import polyborrow.persistence.AbstractFactory;

/** Fenêtre JavaFX du prototype de connexion. */
public final class LoginFrame extends Application {
    /** Assemble les couches puis affiche le formulaire. */
    @Override
    public void start(Stage stage) {
        var users = AbstractFactory.getFactory().createUserDAO();
        var controller = new LoginController(new LoginFacade(new AuthenticationService(users)));

        var identifier = new TextField();
        identifier.setId("identifier");
        var identifierLabel = new Label("Identifiant");
        identifierLabel.setLabelFor(identifier);
        var password = new PasswordField();
        password.setId("password");
        var passwordLabel = new Label("Mot de passe");
        passwordLabel.setLabelFor(password);
        var login = new Button("Login");
        login.setId("login");
        login.setDefaultButton(true);
        var result = new Label();
        result.setId("result");
        result.setWrapText(true);
        login.setOnAction(event -> controller.login(identifier, password, result));

        var form = new VBox(10, new Label("Connexion à PolyBorrow"), identifierLabel, identifier,
                passwordLabel, password, login, result);
        form.setPadding(new Insets(24));
        stage.setTitle("PolyBorrow");
        stage.setScene(new Scene(form, 390, 285));
        stage.show();
    }

    /** Démarre JavaFX. */
    public static void main(String[] args) {
        launch(args);
    }
}
