/*
 * Cartouche d'identification :
 * RENAUD Nathan / GIORZA William
 * Groupe    : GA
 * Programme : TPPressing1
 *             Objectifs : encapsulation, héritage, polymorphisme, constantes. 
 * Date      : 04/12/2026
 */

package tppressing;

public class PrestationStandard extends Prestation {

    public PrestationStandard(char categorie) {
        super(categorie);
    }
    
    // Prix du détachage (ligne 2 du tableau des tarifs)
    @Override
    public double detachage (double[][] tabTarifs) {
        return tabTarifs[2][colonne()];
    }
    
    // Lavage + séchage + détachage, plus le repassage (ligne 3) toujours inclus
    @Override
    public double nettoyage (double[][] tabTarifs) {
        return super.nettoyage(tabTarifs) + tabTarifs[3][colonne()];
    }
    
    @Override
    public String toString () {
        return "["+super.toString()+"]";
    }
    
}
