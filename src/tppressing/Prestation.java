/*
 * Cartouche d'identification :
 * RENAUD Nathan / GIORZA William
 * Groupe    : GA
 * Programme : TPPressing1
 *             Objectifs : encapsulation, héritage, polymorphisme, constantes. 
 * Date      : 04/12/2026
 */

package tppressing;

public class Prestation {
    
    private char categorie;
    
    public Prestation (char categorie){
        this.categorie=categorie;
    }
    
    // Numéro de colonne dans le tableau des tarifs : A -> 0, B -> 1, C -> 2
    protected int colonne() {
        return categorie - 'A';
    }
    
    // Prix du lavage (ligne 0 du tableau des tarifs)
    public double lavage (double[][] tabTarifs) {
        return tabTarifs[0][colonne()];
    }
    
    // Prix du séchage (ligne 1 du tableau des tarifs)
    public double sechage (double[][] tabTarifs) {
        return tabTarifs[1][colonne()];
    }
    
    // Pas de détachage par défaut (prestation express)
    public double detachage (double[][] tabTarifs) {
        return 0;
    }
    
    // Prix total = somme des phases
    public double nettoyage (double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs);
    }
    
    
    public String versFichier() {
        return "" + categorie;
    }
    
    
    @Override
    public String toString () {
        return "["+categorie+"]";
    }
    
}
