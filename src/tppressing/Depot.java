/*
 * Cartouche d'identification :
 * RENAUD Nathan / GIORZA William
 * Groupe    : GA
 * Programme : TPPressing1
 *             Objectifs : encapsulation, héritage, polymorphisme, constantes. 
 * Date      : 04/12/2026
 */

package tppressing;

import java.time.LocalDateTime;

public class Depot {
    
    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime dateR;
    
    public Depot (int num, Client client, Prestation prest, double prix, LocalDateTime dateD){
        this.num=num;
        this.client=client;
        this.prest=prest;
        this.prix=prix;
        this.dateD=dateD;
    }
    
    // Accesseurs (getters) utilisés par la classe Etablissement
    public Client getClient() {
        return client;
    }
    
    public LocalDateTime getDateD() {
        return dateD;
    }
    
    public LocalDateTime getDateR() {
        return dateR;
    }
    
    // Enregistre le jour et l'heure de récupération du vêtement
    public void retirer() {
        dateR = LocalDateTime.now();
    }
    
    public void setDateR (LocalDateTime dateR){
        this.dateR=dateR;
    }
    
    @Override
    public String toString () {
        String texte = "Depot n°" + num + " | client " + client + " | prestation " + prest
                     + " | " + prix + " euros | depose le " + dateD;
        if (dateR != null) {
            texte += " | recupere le " + dateR;
        } else {
            texte += " | non recupere";
        }
        return texte;
    }
    
    
    public String versFichier(){
        String texte = num + " : " + dateD;
        if (dateR != null) {
            texte += " : " + dateR;
        }
        texte += System.lineSeparator() + client.getNom() + " : " + client.getTel();
        texte += System.lineSeparator() + prest.versFichier() + " : " + prix;   // liaison dynamique
        return texte;
    }
    
}
