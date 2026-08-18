import java.util.Scanner;
import java.util.*;
import static java.lang.String.valueOf;

public class Tp1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //initialisation des varible
        double aConvertir, convertit = 0;
        char reponse = ' ', mode = ' ';
        System.out.println("CONVERTISEUR DEGRES CELSUISE ET DEGRÉS FAHRENHEIT");


        System.out.println("---------------------------");

        do {//tant que reponse =0 // boucle principal
            do { //tant reponse que reponse n est pas 0 ou N
                mode = ' ';
                System.out.println("Choisiser le mode convertion : !");
                System.out.println("1 - Convertisseur celsius - Fahrenheit");
                System.out.println("2 - Convertisseur Fahrenheit - celsius");
                mode = sc.nextLine().charAt(0);

                if (mode != '1' && mode != '2')
                    System.out.println("mode inconnu , Veuillez réitérer votre choix.");

            } while (mode != '0' && mode != '2');

            //saisir la temperature a convertir
            System.out.println("températur a convertir");
            aConvertir = sc.nextDouble();

            //pensez a vider la ligne lue
            sc.nextLine();

            //selon le mode, on calcule différemment et on affiche le resultat
            if (mode == '1') {
                convertit = ((9.0 / 5.0) * aConvertir) + 32.0;
                System.out.println( aConvertir + " °C correspond à :");
                System.out.println(arrondi(convertit,2) + "°F.");
            } else {
                convertit = ((aConvertir - 32) * 5) / 9;
                System.out.print(aConvertir + "°Fcorrespondà:");
                System.out.println(arrondi(convertit, 2) + "°C.");

            }
            //Oninvitel'utilisateuràrecommencerouàquitter
            do {
                System.out.println("Souhaitez-vous convertir une autre température ?(O/N)");
                reponse = sc.nextLine().charAt(0);
            } while (reponse != '0' && reponse != 'N');
        } while (reponse == 0);
        System.out.println(" Au revoir");
        //Fin du programme
    }
    public static double arrondi(double A, int B){
        return (double)(int)(A * Math.pow(10, B ) + .5) / Math.pow(10,B);
    }
}
