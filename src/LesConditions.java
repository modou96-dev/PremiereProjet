import static java.lang.String.valueOf;


public class LesConditions {


    public static void main(String[] args) {

      //  int i = 0 ;
      //  if (i < 0 )
      //      System.out.print("le nombre est negatif");
//        else if (i > 0)
//            System.out.print("le nombre est positif");
//        else
//            System.out.print("le nombre est null");

        /**
         * les conditions multiples
         * les intervall
         */
//        int i = 58 ;
//        if (i < 100  && i > 100 )
//            System.out.print("le nombre est bien dans l intervall");
//        else
//            System.out.print("le nombre n est pas dans l intervall");

        /**
         * Switch
         */

//        int note = 1 ;
//        switch (note)
//        {
//            case 0 :
//                System.out.print("ouch");
//                break;
//            case 10:
//                System.out.print("Vous avez juste la moyenne");
//                break;
//            case 20:
//                System.out.print("vous etes parfait");
//                break;
//            default:
//                System.out.print("il faut d avantage travailler bien");
//        }

        /**
         * type string
         * chain de caractere
         */
        String chaine = "Bonjour";
        switch (chaine)
        {
            case "Bonjour":
            System.out.print("bonjour monsieur");
            break;
            case "Bonsoir":
            System.out.print("bonsoir monsieur");
            break;
            default:
            System.out.print("je ne vous saleur pas");

        }
    }

}
