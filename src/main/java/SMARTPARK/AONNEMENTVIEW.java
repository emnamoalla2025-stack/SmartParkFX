package SMARTPARK;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
    public class AbonnementView {

        private final ComboBox<Etudiant> combo = Outils.comboEtudiants();
        private final Button creer = new Button("Creer");
        private final Button renouveler = new Button("Renouveler");
        private final Button suspendre = new Button("Suspendre");
        private final Button annuler = new Button("Annuler");
        private final Label etat = new Label("Aucun etudiant selectionne.");
        private final VBox root;

        public AbonnementView() {
            root = new VBox(12, new Label("Etudiant :"), combo,
                    new HBox(10, creer, renouveler, suspendre, annuler), etat);
            root.setPadding(new Insets(15));
        }

        public Parent getRoot() { return root; }
        public ComboBox<Etudiant> getCombo() { return combo; }
        public Button getCreer() { return creer; }
        public Button getRenouveler() { return renouveler; }
        public Button getSuspendre() { return suspendre; }
        public Button getAnnuler() { return annuler; }
        public Label getEtat() { return etat; }
    }

