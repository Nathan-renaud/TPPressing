/*
 * Cartouche d'identification :
 * RENAUD Nathan / GIORZA William
 * Groupe    : GA
 * Programme : TPPressing1
 *             Objectifs : encapsulation, héritage, polymorphisme, constantes. 
 * Date      : 04/12/2026
 */

package tppressing;

public class PrestationIntensive extends PrestationStandard {
    
    private int typeTache;
    private static final double [] MAJORATIONS = {0.1,0.2,0.3,0.4};
    
    public PrestationIntensive (char categorie, int typeTache){
        super(categorie);
        this.typeTache=typeTache;
    }
    
    // Lavage majoré selon le type de tache
    @Override
    public double lavage (double[][] tabTarifs) {
        return super.lavage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
    }
    
    // Détachage majoré selon le type de tache
    @Override
    public double detachage (double[][] tabTarifs) {
        return super.detachage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1]);
    }
    
    // nettoyage() est héritée de PrestationStandard : grâce au polymorphisme,
    // elle appelle automatiquement les versions majorées de lavage() et detachage()
    
    
    // Ligne du fichier : catégorie puis type de tache, par exemple "A : 1"
    @Override
    public String versFichier() {
        return super.versFichier() + " : " + typeTache;
    }
    
    @Override
    public String toString () {
        return "["+super.toString()+"; "+typeTache+"]";
    }
    
}
