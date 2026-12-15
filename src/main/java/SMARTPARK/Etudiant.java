package SMARTPARK;

import java.time.LocalDate;
import java.util.ArrayList;

//ATTRIBUTS DE LA CLASSE ETUDIANT
    public class Etudiant {
    private String CIN;
    private String nom;
    private String prenom;
    private int numetudiant;
    private String email;
    private String tel;
    private static ArrayList<Etudiant> ListeEtudiants = new ArrayList<>();  //Static car elle appartient pas a un seul objet mais toutte la classe.
    private Abonnement abonnement;

    //METHODES DE LA CLASSE ETUDIANT
    //CONSTRUCTEUR PARAMETREE
    public Etudiant(String CIN, String nom, String prenom, int numetudiant, String email, String tel) {
        this.CIN=CIN;
        this.setNom(nom);
        this.setPrenom(prenom);
        this.setNumetudiant(numetudiant);
        this.setTel(tel);
        this.setEmail(email);
    }

    public static ArrayList<Etudiant> getListeEtudiants() {
        return ListeEtudiants;
    }

    public static void setListeEtudiants(ArrayList<Etudiant> listeEtudiants) {
        ListeEtudiants = listeEtudiants;
    }


    //L'ENCAPSULATION
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {

        if (nom == null || !nom.matches("[\\p{L} '-]+")) { //\p{L} correspond au lettres de toutes les languages
            throw new IllegalArgumentException("Nom doit contenir que des lettres.");
        }
        this.nom = nom;
    }


    public String getPrenom() {
        return prenom;
    }


    public void setPrenom(String prenom) {
        if (prenom == null || !prenom.matches("[\\p{L} '-]+"))
            throw new IllegalArgumentException("Le prenom doit contenir seulement des lettres.");
        this.prenom = prenom;
    }

    public int getNumetudiant() {
        return numetudiant;
    }

    public void setNumetudiant(int numetudiant) {
        if (numetudiant == 0) {
            System.out.println("Numero etudiant ne peut pas etre null!");
        }
        this.numetudiant = numetudiant;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email invalide.");
        }

        this.email = email;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        if (tel == null || !tel.matches("\\d{8}")) {
            throw new IllegalArgumentException("Le telephone doit contenir 8 chiffres.");
        }
        this.tel = tel;
    }

    public String getCIN() {
        return CIN;
    }

    public Abonnement getAbonnement() {
        return abonnement;
    }

    public void setAbonnement(Abonnement abonnement) {
        this.abonnement = abonnement;
    }


    //METHODE AJOUT ETUDIANT  ( l'ajout d'un etudiant a la liste etudiant)
    public static boolean Ajout_etudiant(Etudiant e) {
        if (e == null) {
            System.out.println("Rempli les données de l'etudiant!");
            return false;
        }
        for (Etudiant et : getListeEtudiants()) {
            if (et.getCIN().equals(e.getCIN())) {
                System.out.println("Cet etudiant existe deja !");
                return false;
            }
        }

        getListeEtudiants().add(e);
        System.out.println("Etudiant ajouté avec succes!");
        return true;
    }


    //METHODE MODIFIER ETUDIANT
    public static void mod_etudiant(String CIN, String nouv_nom, String nouv_prenom, String nouv_email, String nouv_tel) {
        for (Etudiant e : getListeEtudiants()) {
            if (e.getCIN().equals(CIN)) {
                e.setNom(nouv_nom);
                e.setPrenom(nouv_prenom);
                e.setEmail(nouv_email);
                e.setTel(nouv_tel);
                System.out.println("Etudiant modifié avec succès!");
                return;
            }
        }

        System.out.println("Etudiant introuvable!");
    }


    //METHODE SUPPRIMER ETUDIANT
    public static void supp_etudiant(Etudiant e) {
        for (Etudiant et : getListeEtudiants()) {
            if (et.getCIN().equals(e.getCIN())) {
                getListeEtudiants().remove(et);
                System.out.println("Etudiant supprimé avec succès!");
                return;
            }
        }
        System.out.println("Etudiant introuvable!");
    }


    //FONCTION TOSTRING
    //jai deux options pour utiliser tostring
    //Option 1: Utiliser ma propre methode , qui peut avoir etudiant comme parametre
    //Option 2: Override la methode qui est reside deja dans bibliotheque java
    //j'utilise option 2

    @Override
    public String toString() {
        return "CIN:" + getCIN() +
                "\nNom:" + nom +
                "\nPrenom:" + prenom +
                "\nEmail:" + email +
                "\nTelephone:" + tel;
    }


    //METHODE AFFICHER ETUDIANT (en utilisant methode toString())
    public static void aff_etudiant(Etudiant e) {

        for (Etudiant et : getListeEtudiants()) {
            if (et.getCIN().equals(e.getCIN())) {
                System.out.println(et.toString());
                return;
            }
        }
        System.out.println("Etudiant introuvable!");
    }


    //VERIFIER ABONNEMENT : Verifier si l'etudiant a un abonnement ou pas
    public boolean verifierAbonnement() {
        if(getAbonnement() == null){
            System.out.println("n'a pas d'abonnement.");
            return false;
        }
        if(!getAbonnement().estValide()){
            System.out.println("a un abonnement, mais il est expiré ou suspendu .");
            return false;
        }
        System.out.println("a un abonnement valide.");

        return true ;
    }


    //CONSULTER ABONNEMENT :
    public void consulterAbonnement() {
        if (getAbonnement() == null) {
            System.out.println("cet etudiant na pas dabonnement.");
        } else {
            System.out.println("Abonnement de :" + nom + "" + prenom);
            abonnement.afficherAbonnement();
        }
    }

//RESERVER PLACE
public void reserverPlace(Parking parking, LocalDate date) {
    if (!verifierAbonnement()) {
        System.out.println("Abonnement invalide ou expire !");
        return;
    }

    Place place = parking.trouverPlaceLibre();
    if (place == null) {
        System.out.println("Parking complet !");
        return;
    }

    Reservation r = new Reservation(this, place, date);
    r.creerReservation();
    r.confirmerReservation();
}





}