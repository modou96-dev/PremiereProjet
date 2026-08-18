public class Chien extends Canin {
    public Chien (){

    }
    public Chien(String couleur , int poids,String uniteMesure){
        this.couleur = couleur;
        this.poids = poids ;
        this.uniteMesure=uniteMesure;
    }
    void crier() {
        System.out.println("j'aboie sans raison !");
    }
}
