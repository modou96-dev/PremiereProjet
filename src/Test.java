public class Test {
    public static void main(String [] args){
        Loup l = new Loup("Gris bleuté",20,"kg");
        Chat chat=new Chat("Noir",25,"kg");
        l.boire();
        l.manger();
        l.deplacement();
        l.crier();
        System.out.println(l.toString());

        Chien c = new Chien("Noir" , 15,"kg");
        c.crier();
        System.out.println(c.toString());
        System.out.println(chat.toString());
    }
}
