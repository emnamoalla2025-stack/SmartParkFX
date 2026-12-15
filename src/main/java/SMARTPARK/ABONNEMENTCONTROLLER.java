package SMARTPARK;
public class AbonnementController {

    private final AbonnementView vue;

    public AbonnementController(AbonnementView vue) {
        this.vue = vue;
        Outils.remplirEtudiants(vue.getCombo());

        vue.getCombo().setOnAction(e -> afficher());
        vue.getCreer().setOnAction(e -> creer());
        vue.getRenouveler().setOnAction(e -> action("renouveler"));
        vue.getSuspendre().setOnAction(e -> action("suspendre"));
        vue.getAnnuler().setOnAction(e -> action("annuler"));
    }

    private void creer() {
        Etudiant e = vue.getCombo().getValue();
        if (e == null) {
            Outils.erreur("Choisis un etudiant.");
            return;
        }
        Abonnement a = new Abonnement(e.getNumetudiant(), e);
        a.creerAbonnement();
        e.setAbonnement(a);
        afficher();
    }

    private void action(String nom) {
        Etudiant e = vue.getCombo().getValue();
        if (e == null) {
            Outils.erreur("Choisis un etudiant.");
            return;
        }
        Abonnement a = e.getAbonnement();
        if (a == null) {
            Outils.erreur("Cet etudiant n'a pas d'abonnement.");
            return;
        }
        switch (nom) {
            case "renouveler": a.renouvelerAbonnement(); break;
            case "suspendre": a.suspendreAbonnement(); break;
            case "annuler": a.annulerAbonnement(); break;
        }
        afficher();
    }

    private void afficher() {
        Etudiant e = vue.getCombo().getValue();
        if (e == null) {
            vue.getEtat().setText("Aucun etudiant selectionne.");
            return;
        }
        Abonnement a = e.getAbonnement();
        if (a == null) {
            vue.getEtat().setText(e.getNom() + " n'a pas d'abonnement.");
        } else {
            vue.getEtat().setText("Abonnement de " + e.getNom() + " " + e.getPrenom()
                    + "\nDebut : " + a.getDateDebut()
                    + "\nFin : " + a.getDateFin()
                    + "\nStatut : " + a.getStatut()
                    + "\nValide : " + (a.estValide() ? "oui" : "non"));
        }
    }
}
