public class Chat extends Felin {
    public Chat() {
    }

    public Chat(String couleur, int poids,String uniteMesure) {
        this.couleur = couleur;


        this.poids = poids;
        this.uniteMesure=uniteMesure;
    }


    void crier() {
        System.out.println("je miaule sur les toits !");
    }

}
