import java.util.Objects;

public class Capitale extends Ville{
    private  String monument;

    //constructeur par defaut
    public Capitale(){

      //mot clé appéll la constructeur de la classe mére
        super();
        monument = "Aucun";

        this.nomVille = "Dakar";
    }
    //constructeur d initialisation de la classe capitale
    public Capitale (String nom,int hab, String pays, String monument){
        super(nom,hab,pays);
        this.monument= monument;
    }

    /**
     * Description d'une capitale
     * @return String retourne la description de l'objet
     */
    public String toString(){
        String str = super.toString() + "\n\t ===> " + this.monument + " est un momunent";
        return str;
    }

    /*
    returne le nom du monument
     */
    public String getMonument(){
        return monument;
    }
    //le nom du monument
    public void setMonument(    String monument){
        this.monument = monument;
    }


}
