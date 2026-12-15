package SMARTPARK;

public class Place {

    private int numero;
    private String etat;
    private String type;

    public Place(int numero, String etat, String type) {
        this.numero = numero;
        this.etat = etat;
        this.type = type;

    }

    public int getNumero() {
        return numero;
    }

    public String getEtat() {
        return etat;
    }

    public String getType() {
        return type;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void changerEtat(String nouvelEtat) {
        this.etat = nouvelEtat;
    }

    public boolean estDisponible() {
        return etat.equals("Libre");
    }

    public void reserver() {
        if (estDisponible()) {
            etat = "Reservee";
            System.out.println("Place reservee avec succes.");
        } else {
            System.out.println("Place non disponible.");
        }
    }

    public void liberer() {
        etat = "Libre";
        System.out.println("Place liberee avec succes.");
    }

    public void afficherPlace() {
        System.out.println("Numero : " + numero);
        System.out.println("Etat : " + etat);
        System.out.println("Type : " + type);
    }
    @Override
    public String toString() {
        return "Place{" +
                "numero=" + numero +
                ", etat='" + etat + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
