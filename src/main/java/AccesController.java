
public class AccesController {

    private final AccesView vue;

    public AccesController(AccesView vue) {
        this.vue = vue;
        Outils.remplirEtudiants(vue.getCombo());
        vue.getEntrer().setOnAction(e -> entrer());
        vue.getSortir().setOnAction(e -> sortir());
    }

    private void entrer() {
        Etudiant e = vue.getCombo().getValue();
        if (e == null) {
            Outils.erreur("Choisis un etudiant.");
            return;
        }

        // 1. son vehicule
        Vehicule v = null;
        for (Vehicule ve : Vehicule.getListeVehicule()) {
            if (ve.getProprietaire() == e) {
                v = ve;
                break;
            }
        }
        if (v == null) {
            Outils.erreur("Cet etudiant n'a aucun vehicule.");
            return;
        }

        // 2. sa reservation du jour
        Reservation r = Reservation.chercherReservation(e);
        if (r == null) {
            Outils.erreur("Pas de reservation confirmee pour aujourd'hui.");
            return;
        }

        // 3. la barriere
        Donnees.BARRIERE.fermer();
        Donnees.BARRIERE.controlerAcces(e);
        if (!Donnees.BARRIERE.isOuverte()) {
            Outils.erreur("Acces refuse : abonnement invalide.");
            return;
        }

        // 4. le stationnement
        try {
            Stationnement s = new Stationnement(Donnees.prochainIdStationnement++, v, r.getPlace());
            s.enregistrerEntree();
            Donnees.STATIONNEMENTS.add(s);
            vue.getJournal().appendText("ENTREE : " + s.afficher() + "\n");
        } catch (IllegalStateException ex) {
            Outils.erreur(ex.getMessage());
        }
    }

    private void sortir() {
        Etudiant e = vue.getCombo().getValue();
        if (e == null) {
            Outils.erreur("Choisis un etudiant.");
            return;
        }
        for (Stationnement s : Donnees.STATIONNEMENTS) {
            if (s.getVehicule().getProprietaire() == e
                    && s.getHeureEntree() != null && s.getHeureSortie() == null) {
                try {
                    s.enregistrerSortie();
                    Donnees.BARRIERE.fermer();
                    vue.getJournal().appendText("SORTIE : " + s.afficher() + "\n");
                } catch (IllegalStateException ex) {
                    Outils.erreur(ex.getMessage());
                }
                return;
            }
        }
        Outils.erreur("Aucun stationnement en cours pour cet etudiant.");
    }
}
