/*
 * Cartouche d'identification :
 * RENAUD Nathan / GIORZA William
 * Groupe    : GA
 * Programme : TPPressing1
 *             Objectifs : encapsulation, héritage, polymorphisme, constantes. 
 * Date      : 04/12/2026
 */

package tppressing;

public class PrestationExpress extends Prestation {
    
    private boolean repassage;
    
    public PrestationExpress (char categorie, boolean repassage){
        super(categorie);
        this.repassage=repassage;
    }
    
    // Lavage + séchage + repassage (ligne 3) seulement si demandé
    @Override
    public double nettoyage (double[][] tabTarifs) {
        double prix = super.nettoyage(tabTarifs);
        if (repassage) {
            prix += tabTarifs[3][colonne()];
        }
        return prix;
    }
    
    
    @Override
    public String versFichier() {
        return super.versFichier() + " : " + repassage;
    }
    
    
    @Override
    public String toString () {
        return "["+super.toString()+"; "+repassage+"]";
    }
    
}
