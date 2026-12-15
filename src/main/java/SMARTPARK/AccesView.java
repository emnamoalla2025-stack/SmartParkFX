import SMARTPARK.Etudiant;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AccesView {

    private final ComboBox<Etudiant> combo = Outils.comboEtudiants();
    private final Button entrer = new Button("Entrer (barriere + stationnement)");
    private final Button sortir = new Button("Sortir");
    private final TextArea journal = new TextArea();
    private final VBox root;

    public AccesView() {
        journal.setEditable(false);
        root = new VBox(10, new Label("Etudiant :"), combo,
                new HBox(10, entrer, sortir), new Label("Journal :"), journal);
        root.setPadding(new Insets(15));
        VBox.setVgrow(journal, Priority.ALWAYS);
    }

    public Parent getRoot() { return root; }
    public ComboBox<Etudiant> getCombo() { return combo; }
    public Button getEntrer() { return entrer; }
    public Button getSortir() { return sortir; }
    public TextArea getJournal() { return journal; }
}

