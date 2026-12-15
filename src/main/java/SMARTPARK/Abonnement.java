package SMARTPARK;

import java.time.LocalDate;

public class Abonnement {

    // ===== Attributs =====
    private int idAbonnement;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String statut; // Actif, Expiré, Suspendu
    private Etudiant etudiant;

    // ===== Constructeurs =====
    public Abonnement() {
    }

    public Abonnement(int idAbonnement, Etudiant etudiant) {
        this.idAbonnement = idAbonnement;
        this.etudiant = etudiant;
    }

    // ===== Getters / Setters =====
    public int getIdAbonnement() {
        return idAbonnement;
    }

    public void setIdAbonnement(int idAbonnement) {
        this.idAbonnement = idAbonnement;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    // ===== Méthodes =====

    /** Crée un abonnement d'un mois à partir d'aujourd'hui. */
    public void creerAbonnement() {
        this.dateDebut = LocalDate.now();
        this.dateFin = dateDebut.plusMonths(1);
        this.statut = "Actif";
        System.out.println("Abonnement créé.");
    }

    /** Prolonge l'abonnement d'un mois (à partir de la fin actuelle si encore valide, sinon d'aujourd'hui). */
    public void renouvelerAbonnement() {
        if (statut == null) {
            System.out.println("Aucun abonnement à renouveler.");
            return;
        }
        LocalDate base = (dateFin != null && dateFin.isAfter(LocalDate.now()))
                ? dateFin
                : LocalDate.now();
        this.dateFin = base.plusMonths(1);
        this.statut = "Actif";
        System.out.println("Abonnement renouvelé jusqu'au " + dateFin);
    }

    /** Suspend l'abonnement s'il est actif. */
    public void suspendreAbonnement() {
        if ("Actif".equals(statut)) {
            this.statut = "Suspendu";
            System.out.println("Abonnement suspendu.");
        } else {
            System.out.println("Seul un abonnement actif peut être suspendu.");
        }
    }

    /** Annule l'abonnement : il devient expiré dès aujourd'hui. */
    public void annulerAbonnement() {
        this.statut = "Expiré";
        this.dateFin = LocalDate.now();
        System.out.println("Abonnement annulé.");
    }

    /** Un abonnement est valide s'il est actif et que la date de fin n'est pas dépassée. */
    public boolean estValide() {
        return "Actif".equals(statut)
                && dateFin != null
                && !LocalDate.now().isAfter(dateFin);
    }

    public void afficherAbonnement() {
        System.out.println("===== Abonnement n°" + idAbonnement + " =====");
        System.out.println("Étudiant : " + (etudiant != null ? etudiant.getNom() + " " + etudiant.getPrenom() : "non défini"));
        System.out.println("Début    : " + dateDebut);
        System.out.println("Fin      : " + dateFin);
        System.out.println("Statut   : " + statut);
        System.out.println("Valide   : " + (estValide() ? "oui" : "non"));
    }
    @Override
    public String toString() {
        return "Abonnement n°" + idAbonnement + " | " + statut + " | " + dateDebut + " -> " + dateFin;
    }
}