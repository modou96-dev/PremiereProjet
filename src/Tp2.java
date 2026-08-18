import java.util.Locale;

public class Tp2 {
    public static void main(String[] args) {

        /*
        les methodes
         */

//        String chaine = new String("coucou tout le mode !"),
//                chaine2 = new String();
//        chaine2= chaine.toUpperCase();
//
//        System.out.println(chaine2);

        /*
          La méthode length
           renvoie la longueur d’une chaîne de caractères (en comptant les espace)
         */

//        String chaine = new String("coucou ! ");
//                int longueur = 0;
//                longueur = chaine.length();
//        System.out.println(longueur);


//        String str1 = new String("coucou"),
//                str2 = new String("coucou");
//        if (str1.equals(str2))
//        System.out.println("les deux chaines sont identiques ! ");
//        else
//        System.out.println("les deux chaines sont différents");

//        String nbre = new String("1234567");
//        char carac = nbre.charAt(4);{
//            System.out.println(carac);
//        }


        String mot = new String("anticonstitutionnellement");
        int n = 0;

       n = mot.indexOf('i');
        System.out.println(n);

       n = mot.lastIndexOf('t');
        System.out.println(n);

        n = mot.indexOf("ti");
        System.out.println(n);

        n = mot.lastIndexOf("ti");
        System.out.println(n);

//        n = mot.indexOf('x');
//        System.out.println(n);

        double y=0.0;
        double x = y ;
        x =  Math.random();

        double sin = Math.sin(120);

        double cos = Math.cos(120);
        System.out.println("le cos est de " + cos);

        double tan = Math.tan(110);
        System.out.println("le tan est de " + tan);

        double abs = Math.abs(-120.25);
        System.out.println("le abs est de " + abs);

         int d = 2;
        int exp = (int) Math.pow(d , 5);
        System.out.println("Bonjour exp  0 est = " + exp);
        System.out.println("Bonjour sin " + sin);

        System.out.println(x);

    }
}
