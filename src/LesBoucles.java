import java.util.Scanner;
import java.util.*;
import java.lang.String;

/*
cette boucle force l utilisateur a tapé soit '0',soit 'N' pour que le programme continu
 */

public class LesBoucles
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //varible vide
//        String prenom;
//        //initialise a zero par oui
//        char reponse = '0';
//
//        Scanner Sc  = new Scanner(System.in);
//
//        while (reponse == '0')
//        {
//            System.out.print("Donnez un prenom : ");
//
//            //on récuper le prenom
//            prenom = sc.nextLine();
//
//            //on affiche notre phrace avec le prenom
//            System.out.print("Bonjour " + prenom + " Comment tu vas !");
//
//            //on demande si la personne peut faire une autres essai
//            System.out.print("Voulais vous ressayer  (0/N)");
//
//            //on rcuper la reponse de
//            reponse = sc.nextLine().charAt(0);
//        }
//        System.out.print("Au revoir...");

        /*
        cette boucle nous permett d repéter une instruction
         */

//        int a = 1 , b = 15 ;
//        while (++a < b) {
//            System.out.println("coucou " + a + "fois  !!" );
//
//        }

        /*
        les boucles do while, ici on a pas besoin d unitialiser car la condt excut au moins une fois
         */

//        String prenom = new String();
//
//        char reponse = ' ';
//
//        Scanner Sc = new Scanner(System.in);
//
//        do{
//            System.out.println("Donnez un prenom ");
//            prenom = sc.nextLine();
//            System.out.println("Bonjour " + prenom + "comment tu vas");
//
//            do{
//                System.out.println("voulez vous ressayer  ?( 0/N)");
//                reponse = Sc.nextLine().charAt('0');
//            }while (reponse != '0' &&  reponse != 'N');
//        }while (reponse == '0');
//            System.out.println("au revoir");

            /*
            le boucl for
             */
//        for (int i = 1 ; i <= 10 ; i ++ )
//
//        System.out.println("voici la ligne" + i);

//        for (int i = 10 ; i >= 0 ; i--)
//        {
//            System.out.println("il reste " +i+ "ligne a ecrit" );
//        }
        for (int i = 0 , j = 2 ; (i < 10 && j < 6 ); i++  ,  j +=2){
            System.out.println("i = " +i+ "  j = " +j );
        }


    }

}
