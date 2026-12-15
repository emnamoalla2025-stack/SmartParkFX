package SMARTPARK;

import java.time.Duration;
import java.time.LocalDateTime;

public class Stationnement implements Affichable {
    private int idStationnement;
    private LocalDateTime heureEntree;
    private LocalDateTime heureSortie;
    private Vehicule vehicule;
    private Place place;

    public Stationnement(int idStationnement, Vehicule vehicule, Place place) {
        this.idStationnement = idStationnement;
        this.vehicule = vehicule;
        this.place = place;
    }

    public void enregistrerEntree() {
        if (heureEntree != null) {
            throw new IllegalStateException("Entrée déjà enregistrée");
        }
        if (!place.estDisponible()) {
            throw new IllegalStateException("Place non disponible");
        }
        heureEntree = LocalDateTime.now();
        place.changerEtat("Occupee");  //HERE
    }

    public void enregistrerSortie() {
        if (heureEntree == null || heureSortie != null) {
            throw new IllegalStateException("Aucun stationnement en cours");
        }
        heureSortie = LocalDateTime.now();
        place.liberer();
    }

    public Duration calculerDuree() {
        if (heureEntree == null) {
            return Duration.ZERO;
        }
        LocalDateTime fin = (heureSortie != null) ? heureSortie : LocalDateTime.now();
        return Duration.between(heureEntree, fin);
    }

    public void afficherStationnement() {
        System.out.println(afficher());
    }

    @Override
    public String afficher() {
        return "Stationnement " + idStationnement
                + " | " + vehicule.getMatricule()
                + " | place " + place.getNumero()
                + " | " + calculerDuree().toMinutes() + " min";
    }

    public int getIdStationnement() { return idStationnement; }
    public LocalDateTime getHeureEntree() { return heureEntree; }
    public LocalDateTime getHeureSortie() { return heureSortie; }
    public Vehicule getVehicule() { return vehicule; }
    public Place getPlace() { return place; }
}
