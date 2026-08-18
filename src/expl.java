import java.util.*;

public class expl {

    public static void main(String[] args){
        Ville v = new Ville();
        Ville v1 = new Ville(" Marseille", 3463, "France");
        Ville v2 = new Ville(" Rio", 12340, "Brésil");

//           System.out.println("\n v = "+v.getNom() + " ville de " +v.getNombreHabitants()+
//                " habitants se situant en "+v.getNomPays());

//        System.out.println("v1 = " +v1.getNom()+ "  ville de "+v1.getNombreHabitants()+
//                " habitants se situant en " +v1.getNomPays());

//        System.out.println("v2 = " +v2.getNom()+ " ville de " +v2.getNombreHabitants()+
//                " habitants se situant en " +v2.getNomPays()+ "\n\n");

        // nous allons interchager les villes v1 et v2 par l intermediaire d'un autres objet ville

      //  Ville temp = new Ville();
     //   temp = v1 ;
     //   v1 = v2 ;
      //  v2 = temp ;
//
//        System.out.println("v1 =" +v1.getNom()+ " ville de "+v1.getNombreHabitants() +
//                " habitants se en " +v1.getNomPays());
//
//        System.out.println("v2 = " +v2.getNom() +" ville de " +v2.getNombreHabitants()+
//                " habitants se situants en"+v2.getNomPays());

        // setter servent a modifier les attribut d'un objet

      //  v1.setNom(" Hong kogn");
      //  v2.setNomPays("djiboutti");
      //  v2.setNom("SENEGAL");

//        System.out.println("v1 =" +v1.getNom() + " ville de " +v1.getNombreHabitants()+
//                " habitants se situant en " +v1.getNomPays());
//
//        System.out.println("v2 = "+v2.getNom() + " ville de "+v2.getNombreHabitants()+
//                " habitants se situant en " +v2.getNomPays());

//        System.out.println("n\n"+v1.decrisToi());
//        System.out.println(v.decrisToi());
//        System.out.println(v1.decrisToi()+"\n\n");
//        System.out.println(v1.comparer(v2));

        //les variable de classe

//        System.out.println("le nombre d'instance de la classe ville est :" +
//                Ville.nbreInstances);
//        System.out.println("le nombre d'instance de la classe ville est :"+
//                Ville.getNombreInstancesBis());
//        System.out.println("le nombre d'instance de la classe ville est :" +
//                Ville.nbreInstances);
//        System.out.println("le nombre d'instance de la classe ville est :" +
//                Ville.getNombreInstancesBis());
//        System.out.println("le nombre d'instance de la classe ville est :" +
//                Ville.nbreInstances);
//        System.out.println("le nombre d'instance de la classe ville est :" +
//                Ville.getNombreInstancesBis());
//
        //exemple
//        Capitale cap = new Capitale("Paris" , 54321, "France" ,"la toure Eiffel");
//        System.out.println("\n"+cap.decrisToi());

                    /*
                       Le polymorphisme
                     */
        //Definition d un tableau de ville
        Ville[] tableau = new Ville[6];

        // Définition d'un tableau de noms de villes et un autre de nombres
        //d'habitants
        String[] tab = {"Marseille", "Lille", "caen", "lyon", "paris","nantes"};
        int[] tab2 = {123456, 78456, 654987, 75832165, 1594, 213};

        //Les trois premiers éléments du tableau seront des villes
        //et le reste,des capitales
        for(int i = 0; i < 6 ; i++){
            if (i<3){
                Ville V = new Ville(tab[i], tab2[i], "france");
                tableau[i]= V ;
            }
            else {
                Capitale C = new Capitale(tab[i], tab2[i], "france",
                        "la tour Eiffel");
                tableau[i] = C ;
            }
        }
        //ilne nous reste plus qu a décrire tout notre tableau
        for(Ville V : tableau){
            System.out.println(V.toString()+"\n");
        }
    }


}
