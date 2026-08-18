abstract class Animal {

     //la methode normal
    protected    String couleur;
    protected  int poids;
    protected  String uniteMesure;

    protected void manger () {
        System.out.println("Je mange de la viande.");
    }
    protected void  boire(){
        System.out.println("Je bois de l'eau !");
    }
       //methode abstrait
    abstract void deplacement ();

    abstract void  crier();
    @Override
    public String toString() {
        return "Animal{" +
                "couleur='" + couleur + '\'' +
                ", poids=" + poids +
                ", uniteMesure='" + uniteMesure + '\'' +
                '}';
    }
}
