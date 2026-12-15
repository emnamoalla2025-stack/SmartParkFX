package SMARTPARK;

//Classe fille de Vehicule
public class Voiture  extends Vehicule {
    public Voiture(String matricule , String marque , String couleur, Etudiant proprietaire ){
        super(matricule , marque , couleur , "Voiture", proprietaire);}
    @Override
public int getNombreRoues() {
    return 4;
}
}