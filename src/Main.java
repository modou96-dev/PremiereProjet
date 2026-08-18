//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//void main() {
//
//    System.out.println("Bonjour Modou");
//
//    for (int i = 1; i < 5; i++) {
//        System.out.printf(" i= " + i);
//
//    }
//}

import static java.lang.String.valueOf;

public static void main(String [] args) {
//    System.out.print("Bonjour tout le monde ! \t");
//    System.out.print(" Je suis Etudiant");
//    System.out.print(" En informatique");
//    String phrasse;
//    phrasse = "tit et gommis";
//    System.out.println(phrasse);

    /**
     * division entier
     */



   // double nbre1= 10 , nbre2 = 3 ;
 //int resultat= (int) (nbre1 / nbre2 );
   // System.out.println("le résultat est = " + resultat  );

    /**
     * consversion un nombre entier en format decimal
     * le rsultat sera 123.0
     */
    
   // double nbre1=123 ;
   // double resultat= (double) (nbre1);
  //  System.out.println("le résultat est = " + resultat  );

    int nobre1 = 3 , nobre2 = 2 ;
    double resultat = (double) (nobre1 / nobre2);
    System.out.println("le resultat est de " + resultat);

    int nbre1 = 3 , nbre2 = 2 ;
    double resultaat = (double)(nbre1)/ (double)(nbre2);
    System.out.println("le resultat est " + resultaat);  ;

    int i = 12 ;
    String j = new String();
    j= j.valueOf(i);
    int k = Integer.valueOf(j).intValue();
    System.out.println("le resultat est : " +j);

}
