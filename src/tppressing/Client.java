/*
 * Cartouche d'identification :
 * RENAUD Nathan / GIORZA William
 * Groupe    : GA
 * Programme : TPPressing1
 *             Objectifs : encapsulation, héritage, polymorphisme, constantes. 
 * Date      : 04/12/2026
 */

package tppressing;

public class Client {
    
    private String nom;
    private String tel;
    private String email;
    
    public Client (String nom, String tel){
        this.nom=nom;
        this.tel=tel;
    }
    
    public Client (String nom, String tel, String email){
        this.nom=nom;
        this.tel=tel;
        this.email=email;
    }
    
    public String getNom() {
        return nom;
    }
    
    public String getTel() {
        return tel;
    }
    
    @Override
    public String toString () {
        return "["+nom+"; "+tel+"; "+email+"]";
    }
    
    public boolean placerApres (Client autre){
        
        for (int i = 0; i < this.nom.length(); i++) {
            if (i >= autre.nom.length()) return true;
            if (this.nom.charAt(i) != autre.nom.charAt(i)) {
                return this.nom.charAt(i) > autre.nom.charAt(i);
            }
        }
        if (this.nom.length() < autre.nom.length()) return false;

        for (int i = 0; i < this.tel.length(); i++) {
            if (i >= autre.tel.length()) return true;
            if (this.tel.charAt(i) != autre.tel.charAt(i)) {
                return this.tel.charAt(i) > autre.tel.charAt(i);
            }
        }
        return false;
    }
    
    
    public String versFichier(){
        String texte = nom + " : " + tel;
        // on teste null EN PREMIER, sinon email.equals(...) planterait quand email vaut null
        if (!(email == null || email.equals(""))) {
            texte += " : " + email;
        }
        return texte;
    }
}
