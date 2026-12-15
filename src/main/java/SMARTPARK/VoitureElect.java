package SMARTPARK;

//Classe fille de Vehicule
public class VoitureElect  extends Voiture{
    public VoitureElect(String matricule, String marque , String couleur, Etudiant proprietaire){
        super(matricule, marque , couleur , proprietaire);
        setType("Voiture Electrique");
    }
}
