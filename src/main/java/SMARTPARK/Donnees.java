package SMARTPARK;

import SMARTPARK.Barriere;
import SMARTPARK.Parking;
import SMARTPARK.Place;
import SMARTPARK.Stationnement;

import java.util.ArrayList;


public class Donnees {
    public  static final Parking PARKING = new Parking(1, "IHEC CARTHAGE", 10, "Tunis Carthage");
    public static final Barriere
            BARRIERE = new Barriere ("ENTREE") ;
    public static final
    ArrayList<Stationnement> STATIONNEMENTS = new ArrayList<Stationnement>();
    public static int
            prochainIdStationnement = 1;
    }
