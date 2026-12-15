package SMARTPARK;

import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        //1 _ PARKING / PLACES
        System.out.println("**====PARKING:====**");
        Parking parking = new Parking(1, "IHEC CARTHAGE", 2, "Tunis Carthage");
        parking.ajouterPlace(new Place(1, "Libre", "Normale"));
        parking.ajouterPlace(new Place(2, "Libre", "Normale"));
        System.out.println(parking.afficher());  // HERE

        //2 _ ETUDIANTS

        Etudiant e1 = new Etudiant("12345678", "Moalla", "Emna", 1000, "emna@.com", "23456789");
        Etudiant e2 = new Etudiant("89457201", "Mejri", "Maram", 1001, "Maram@.com", "23459875");
        Etudiant e3 = new Etudiant("56479834", "Ben Doua", "Rami", 1002, "Rami@.com", "34526785");

        // AJOUTER ETUDIANT A LA LISTE
        Etudiant.Ajout_etudiant(e1);
        Etudiant.Ajout_etudiant(e2);
        Etudiant.Ajout_etudiant(e3);
        Etudiant.Ajout_etudiant(e1); // Ca va afficher erreur de doublons


        // 3 _ ABONNEMENTS
        //Pour etudiant 1:
        Abonnement a1 = new Abonnement(1, e1);
        a1.creerAbonnement();
        e1.setAbonnement(a1);
        //Pour etudiant 2:
        Abonnement a2 = new Abonnement(2, e2);
        a2.creerAbonnement();
        e2.setAbonnement(a2);
        //Par exemple : Etudiant 3 : Rami na pas dabonnement

        //Consulter les abonnements
        System.out.println("\nConsultation d'abonnements:");
        e1.consulterAbonnement();
        e2.consulterAbonnement();


        System.out.print("Etudiant" + " " + e1.getNom() + " " + e1.getPrenom() + ":" + " ");
        e1.verifierAbonnement();
        System.out.print("Etudiant" + " " + e2.getNom() + " " + e2.getPrenom() + ":" + " ");
        e2.verifierAbonnement();
        System.out.print("Etudiant" + " " + e1.getNom() + " " + e3.getPrenom() + ":" + " ");
        e3.verifierAbonnement();   //  Etudiant 3 na pas dabonnement

        // 4 _ VEHICULES:
        Vehicule v1 = new Voiture("123TUN24", "Peugeot", "Rouge", e1);
        Vehicule v2 = new VoitureElect("98TUN34", "KIA", "Bleu", e2);
        Vehicule v3 = new Moto("500TUN20", "Yamaha", "Noir", e3);
        Vehicule.ajout_vehicule(v1);
        Vehicule.ajout_vehicule(v2);
        Vehicule.ajout_vehicule(v3);


        //5_ RESERVATIONS:
        System.out.println("\n==RESERVATIONS:==");
        LocalDate aujourdhui = LocalDate.now();
        System.out.println("Etudiant 1:");
        e1.reserverPlace(parking, aujourdhui);
        System.out.println("Etudiant 2:");
        e2.reserverPlace(parking, aujourdhui);
        System.out.println("Etudiant 3:");
        e3.reserverPlace(parking, aujourdhui);

        Reservation.afficherReservations();
        //Revoir le parking apres avoir reserver 2 places
        System.out.println(parking.afficher());

        //6_ BARRIERE

        System.out.println("==BARRIERE:==");
        Barriere barriere = new Barriere("ENTREE");
        barriere.controlerAcces(e1);
        barriere.fermer();
        barriere.controlerAcces(e2);


//Essayons avec letudiant 3

        barriere.controlerAcces(e3);
        barriere.fermer();


//7_ STATIONNEMENT:
        System.out.println("\n==STATIONNEMENT:==");
        //rechercher letat de sa reservation
        Reservation r1 = Reservation.chercherReservation(e1);
        if (r1 != null) {
            Stationnement s1 = new Stationnement(1, v1, r1.getPlace());  //letudiant se stationne dans la place reservée

            try {
                s1.enregistrerEntree();
                System.out.println("Entree enregistrée :" + s1.afficher());

                s1.enregistrerSortie();
                System.out.println("Sortie enregistrée:" + s1.afficher());

            } catch (IllegalStateException ex) {
                System.out.println("Erreur stationnement!" + ex.getMessage());
            }

        }



    //8 ANNULATION DE RESERVATION:
   System.out.println("\n==ANNULATION:==");
        Reservation r3= Reservation.chercherReservation(e3);
        if(r3 != null){
            r3.annulerReservation();
        }
        System.out.println(parking.afficher());

//9 AFFICHABLE : ( polymorphisme avec une interface)
        System.out.println("\n== AFFICHABLE==");
        ArrayList<Affichable> elements = new ArrayList<>();
        elements.add(parking);

        for(Affichable a : elements){
            System.out.println(a.afficher());
        }

        //10 MODIFIER / SUPPRIMER

        System.out.println("==Modifier / Supprimer:");
        //Modification de letudiant 1:
        Etudiant.mod_etudiant("12345678","Moalla","Emna","Emna@.com","12345678");
//Affichage etudiant 2:
        Etudiant.aff_etudiant(e2);
        //Supprimer etudiant 2
        Etudiant.supp_etudiant(e2);
        //Verifier
        Etudiant.aff_etudiant(e2);   // Introuvable car il a ete supprimé

        //Supprimer son vehicule aussi
        Vehicule.supp_vehicule(v2);











}}