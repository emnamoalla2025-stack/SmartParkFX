package SMARTPARK;

//Classe fille de Vehicule
public class Moto extends Vehicule {
    public Moto (String matricule, String marque , String couleur, Etudiant proprietaire){
        super(matricule, marque , couleur , "Moto", proprietaire);
    }
    @Override
    public int getNombreRoues(){return 2;}
}
