public class Loup extends Canin{
    public Loup(){

    }
    public Loup(String couleur , int poids,String uniteMesure){
        this.couleur = couleur;
        this.poids = poids ;
        this.uniteMesure=uniteMesure;
    }
    void  crier(){
        System.out.println("Je hurle a la lune en faisant ouhouh !");
    }
}
