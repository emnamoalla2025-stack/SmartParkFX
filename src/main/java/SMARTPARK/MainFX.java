package SMARTPARK;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainFX extends Application {

    @Override
    public void start(Stage stage) {
        Label titre = new Label("ECOCITY SmartPark");
        titre.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Button bEtudiants = bouton("Etudiants");
        Button bAbonnements = bouton("Abonnements");
        Button bVehicules = bouton("Vehicules");
        Button bReservations = bouton("Reservations");
        Button bAcces = bouton("Acces et stationnement");

        // Chaque clic cree une vue + son controleur et ouvre une nouvelle fenetre
        bEtudiants.setOnAction(e -> {
            EtudiantView v = new EtudiantView();
            new EtudiantController(v);
            fenetre("Etudiants", v.getRoot(), 800, 500);
        });
        bAbonnements.setOnAction(e -> {
            AbonnementView v = new AbonnementView();
            new AbonnementController(v);
            fenetre("Abonnements", v.getRoot(), 450, 300);
        });
        bVehicules.setOnAction(e -> {
            VehiculeView v = new VehiculeView();
            new VehiculeController(v);
            fenetre("Vehicules", v.getRoot(), 750, 500);
        });
        bReservations.setOnAction(e -> {
            ReservationView v = new ReservationView();
            new ReservationController(v);
            fenetre("Reservations", v.getRoot(), 650, 520);
        });
        bAcces.setOnAction(e -> {
            AccesView v = new AccesView();
            new AccesController(v);
            fenetre("Acces et stationnement", v.getRoot(), 600, 420);
        });

        VBox menu = new VBox(12, titre, bEtudiants, bAbonnements, bVehicules, bReservations, bAcces);
        menu.setPadding(new Insets(25));
        menu.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(menu, 320, 360));
        stage.setTitle("SmartPark - Menu");
        stage.show();
    }

    private void fenetre(String titre, Parent racine, double largeur, double hauteur) {
        Stage s = new Stage();
        s.setTitle(titre);
        s.setScene(new Scene(racine, largeur, hauteur));
        s.show();
    }

    private Button bouton(String texte) {
        Button b = new Button(texte);
        b.setMaxWidth(Double.MAX_VALUE);
        return b;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
