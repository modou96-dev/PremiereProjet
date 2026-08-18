import java.util.*;
import java.util.Scanner;

public class lesTableau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char tableauCaractere[] = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h','i','j'};
       int i = 0 ;
       char reponse = ' ' , carac = ' ' ;

       Scanner Sc = new Scanner(System.in);

       do {
           do {
               i = 0 ;
               System.out.println("Rentres une lettre en minuscule , SVP");
               carac = Sc.nextLine().charAt(0);

               //Boucle de rechercher dans le tableau
               while (i < tableauCaractere.length && carac != tableauCaractere[i]   ) i++;

               if (i < tableauCaractere.length)
                   System.out.println("la lettre " +carac+ " se trouve bien dans le tableau ");
               else
                   System.out.println("la lettre " +carac+ " ne se trouve pas dans le tableau");

           } while (i >= tableauCaractere.length);
           do {
               System.out.println("Voulais  vous essayer a nouveau ? (0/N");
               reponse = Sc.nextLine().charAt(0);
           }while (reponse != 'N' && reponse != '0' );

       }while (reponse == '0');
       System.out.println("Au revoir ...");
    }
}


