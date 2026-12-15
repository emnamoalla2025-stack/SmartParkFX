package SMARTPARK;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;  

    public class EtudiantView {

        private final TextField cin = new TextField();
        private final TextField nom = new TextField();
        private final TextField prenom = new TextField();
        private final TextField num = new TextField();
        private final TextField email = new TextField();
        private final TextField tel = new TextField();
        private final CheckBox delegue = new CheckBox("Etudiant delegue");
        private final Button ajouter = new Button("Ajouter");
        private final Button supprimer = new Button("Supprimer la selection");
        private final TableView<Etudiant> table = new TableView<>();
        private final VBox root;

        public EtudiantView() {
            cin.setPromptText("CIN (8 chiffres)");
            nom.setPromptText("Nom");
            prenom.setPromptText("Prenom");
            num.setPromptText("Numero etudiant");
            email.setPromptText("Email");
            tel.setPromptText("Telephone (8 chiffres)");

            table.getColumns().add(Outils.<Etudiant>colonne("CIN", Etudiant::getCIN));
            table.getColumns().add(Outils.<Etudiant>colonne("Nom", Etudiant::getNom));
            table.getColumns().add(Outils.<Etudiant>colonne("Prenom", Etudiant::getPrenom));
            table.getColumns().add(Outils.<Etudiant>colonne("N°", e -> String.valueOf(e.getNumetudiant())));
            table.getColumns().add(Outils.<Etudiant>colonne("Email", Etudiant::getEmail));
            table.getColumns().add(Outils.<Etudiant>colonne("Tel", Etudiant::getTel));
            table.getColumns().add(Outils.<Etudiant>colonne("Role", Etudiant::getRole));

            root = new VBox(10,
                    new HBox(10, cin, nom, prenom),
                    new HBox(10, num, email, tel),
                    new HBox(10, delegue, ajouter, supprimer),
                    table);
            root.setPadding(new Insets(15));
            VBox.setVgrow(table, Priority.ALWAYS);
        }

        public void vider() {
            cin.clear(); nom.clear(); prenom.clear();
            num.clear(); email.clear(); tel.clear();
            delegue.setSelected(false);
        }

        public Parent getRoot() { return root; }
        public TextField getCin() { return cin; }
        public TextField getNom() { return nom; }
        public TextField getPrenom() { return prenom; }
        public TextField getNum() { return num; }
        public TextField getEmail() { return email; }
        public TextField getTel() { return tel; }
        public CheckBox getDelegue() { return delegue; }
        public Button getAjouter() { return ajouter; }
        public Button getSupprimer() { return supprimer; }
        public TableView<Etudiant> getTable() { return table; }
    }



