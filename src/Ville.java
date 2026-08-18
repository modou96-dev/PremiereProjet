import java.util.Objects;

public class Ville {

    protected String nomVille;
    protected String nomPays;
    protected int nbreHabitants;
    protected char categorie;

    //variable public qui comptent les instance
    public static int nbreInstances = 0;

    //varible privée qui comptera aussi les instance
    protected static int nbreInstancesBis = 0;

    //constructeur par défaut
    public Ville() {
        System.out.println("création d'une ville !");
        nomVille = "inconnu";
        nomPays = "inconnu";
        nbreHabitants = 0;
        this.setCategorie();

        //on increment nos variable
        {
            nbreInstances++;
            nbreInstancesBis++;
        }
    }

    //constructeur avec paramétres
    public Ville(String pNom, int pNbre, String pPays) {
        System.out.println("cration d une ville avec les paramétres");
        nomVille = pNom;
        nomPays = pPays;
        nbreHabitants = pNbre;
        this.setCategorie();

        //on incremante nos variable
        nbreInstances++;
        nbreInstancesBis++;

        //Ville Ville1 = new Ville ("Dakar", 1234567 , "Senegal");

        //  Ville Ville2 = new Ville("Thies",95763374,"Senegal");

    }

    /*
           Accesseurs
     */
    public String getNom() {
        return nomVille;
    }
    //retourne le nom du pays

    public String getNomPays() {
        return nomPays;
    }

    public int getNombreHabitants() {
        return nbreHabitants;
    }

    public char getCategorie() {
        return categorie;
    }

    public static int getNombreInstancesBis() {
        return nbreInstancesBis;
    }

    /*
        Mutateurs
     */

    // Définit le nom de la ville
    public void setNom(String pNom) {
        nomVille = pNom;
    }

    //Définit le nom du pays
    public void setNomPays(String pPays) {
        nomPays = pPays;
    }

    //Définit le nombre d'habitants
    public void setNbreHabitants(int nbre) {
        nbreHabitants = nbre;
        this.getCategorie();
    }

    private void setCategorie() {
        int bornesSuperieures[] = {0, 1000, 10000, 100000, 500000, 1000000, 5000000, 10000000};
        char categories[] = {'?', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H'};

        int i = 0;
        while (i < bornesSuperieures.length && this.nbreHabitants > bornesSuperieures[i]) i++;
        this.categorie = categories[i];
    }

    //retourne la description de la ville
    public String toString() {
        return "\t" + this.nomVille + " une vlle de " + this.nomPays +
                " elle comporte : " + this.nbreHabitants +
                " habitants(s)=> elle est donc de categorie : " + this.categorie;
    }

    //retourne une chaine de caracteres selon le resultat de la comparaison

//    public String comparer(Ville v1) {
//        String str = new String();
//        if (v1.getNombreHabitants() > this.nbreHabitants)
//            str = v1.getNom() + " est un ville plus peuplée que " + this.nomVille;
//        else
//            str = this.nomVille + " est un ville plus peuplée que " + v1.getNom();
//        return str;
//    }


    @Override
    public boolean equals(Object obj) {
//        if (o == null || getClass() != o.getClass()) return false;
//        Ville ville = (Ville) o;
//        return nbreHabitants == ville.nbreHabitants && categorie == ville.categorie && Objects.equals(nomVille, ville.nomVille) && Objects.equals(nomPays, ville.nomPays);
        if (this == obj)
            return true;

        if (obj == null)
            return false;

        if (getClass() != obj.getClass())
            return false;

        Ville other = (Ville) obj;
        if (categorie != other.categorie )
            return  false;

        if (nbreHabitants != other.nbreHabitants)
            return false;

        if (nomPays == null){
            if (other.nomPays != null)
                return false ;
        }
        else if (!nomPays.equals(other.nomPays))
            return false;

        if (nomVille == null){
            if (other.nomVille != null)
                return false;
        }
        else  if (!nomVille.equals(other.nomVille))
            return false;
        return true;
    }

    @Override
    public int hashCode() {

        final  int prime = 31;
        int result = 1 ;
        result = prime*result + categorie ;
        result = prime * result + nbreHabitants ;
        result = prime * result + ((nomPays == null) ? 0 :
                nomPays.hashCode());
        result = prime * result + ((nomVille == null) ? 0 :
                nomVille.hashCode());
        return result;
      //  return Objects.hash(nomVille, nomPays, nbreHabitants, categorie);
    }

}
