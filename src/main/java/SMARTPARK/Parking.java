package SMARTPARK;

import java.util.ArrayList;

public class Parking implements Affichable {
    private int idParking;
    private String nom;
    private int capacite;
    private String localisation;
    private ArrayList<Place> places = new ArrayList<>();

    public Parking(int idParking, String nom, int capacite, String localisation) {
        this.idParking = idParking;
        this.nom = nom;
        this.capacite = capacite;
        this.localisation = localisation;
    }

    public void ajouterPlace(Place p) {
        if (places.size() >= capacite) {
            throw new IllegalStateException("Parking complet : capacité atteinte");
        }
        if (chercherPlace(p.getNumero()) != null) {
            throw new IllegalArgumentException("Numéro de place déjà utilisé");
        }
        places.add(p);
    }

    public void supprimerPlace(int numero) {
        places.removeIf(p -> p.getNumero() == numero);
    }

    public Place chercherPlace(int numero) {
        for (Place p : places) {
            if (p.getNumero() == numero) {
                return p;
            }
        }
        return null;
    }

    public int compterPlacesDisponibles() {
        int total = 0;
        for (Place p : places) {
            if (p.estDisponible()) {
                total++;
            }
        }
        return total;
    }

    public boolean verifierDisponibilite() {
        return compterPlacesDisponibles() > 0;
    }

    public void afficherPlaces() {
        for (Place p : places) {
            p.afficherPlace();
        }
    }

    public Place trouverPlaceLibre() {
        for (Place p : places) {
            if (p.estDisponible()) return p;
        }
        return null;
    }

    @Override
    public String afficher() {
        return nom + " (" + localisation + ") : "
                + compterPlacesDisponibles() + " places libres";   // HERE
    }

    public int getIdParking() { return idParking; }
    public String getNom() { return nom; }
    public int getCapacite() { return capacite; }
    public String getLocalisation() { return localisation; }
    public ArrayList<Place> getPlaces() { return new ArrayList<>(places); }
}
