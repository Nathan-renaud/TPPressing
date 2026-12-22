/*
 * Cartouche d'identification :
 * RENAUD Nathan / GIORZA William
 * Groupe    : GA
 * Programme : TPPressing1
 *             Objectifs : encapsulation, héritage, polymorphisme, constantes. 
 * Date      : 04/12/2026
 */

package tppressing;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.IOException;
import java.util.Scanner;

public class TPPressing {

    public static void main(String[] args) throws IOException {
        
        Scanner sc = new Scanner(System.in);
        // lignes : lavage, séchage, détachage, repassage ; colonnes : catégories A, B, C
        double[][] tarifs = {
            {8.0, 12.0, 14.0},
            {4.0, 4.20, 4.40},
            {3.0, 4.50, 5.25},
            {5.0, 5.0,  8.0}
        };
        Etablissement pressing = new Etablissement("Pressing EPF", tarifs);
        
        // Chargement des fichiers (les clients d'abord, les dépôts en ont besoin)
        pressing.depuisFichierClients();
        pressing.depuisFichierDepots();
        
        // Menu
        int choix;
        do {
            System.out.println();
            System.out.println("MENU");
            System.out.println("1 - Afficher les tarifs");
            System.out.println("2 - Ajouter un client");
            System.out.println("3 - Rechercher un client");
            System.out.println("4 - Deposer des vetements");
            System.out.println("5 - Recuperer des vetements");
            System.out.println("6 - Lister les depots d'une date");
            System.out.println("7 - Lister les depots d'un client entre deux dates");
            System.out.println("0 - Quitter (et sauvegarder)");
            System.out.println("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();   // vide la fin de ligne laissée par nextInt
            
            switch (choix) {
                case 1 -> pressing.afficher();
                
                case 2 -> {
                    System.out.println("Nom : ");
                    String nom = sc.nextLine();
                    System.out.println("Telephone : ");
                    String tel = sc.nextLine();
                    if (pressing.rechercher(nom, tel) != null) {      // pas de doublon
                        System.out.println("Ce client existe deja.");
                    } else {
                        System.out.println("Email (laisser vide si aucun) : ");
                        String email = sc.nextLine();
                        Client c;
                        if (email.isBlank()) {
                            c = pressing.ajouter(nom, tel);
                        } else {
                            c = pressing.ajouter(nom, tel, email);
                        }
                        if (c == null) {
                            System.out.println("Tableau des clients plein.");
                        } else {
                            System.out.println("Client ajoute : " + c);
                        }
                    }
                }
                
                case 3 -> {
                    System.out.println("Nom : ");
                    String nom = sc.nextLine();
                    System.out.println("Telephone : ");
                    String tel = sc.nextLine();
                    Client c = pressing.rechercher(nom, tel);
                    if (c == null) {
                        System.out.println("Client introuvable.");
                    } else {
                        System.out.println("Client trouve : " + c);
                    }
                }
                
                case 4 -> pressing.deposer();
                
                case 5 -> pressing.retirer();
                
                case 6 -> {
                    System.out.println("Date (format aaaa-mm-jj, par exemple 2026-12-07) : ");
                    LocalDate date = LocalDate.parse(sc.nextLine());
                    pressing.lister(date);
                }
                
                case 7 -> {
                    System.out.println("Nom : ");
                    String nom = sc.nextLine();
                    System.out.println("Telephone : ");
                    String tel = sc.nextLine();
                    System.out.println("Date de debut (aaaa-mm-jj) : ");
                    LocalDate dateDeb = LocalDate.parse(sc.nextLine());
                    System.out.println("Date de fin (aaaa-mm-jj) : ");
                    LocalDate dateFin = LocalDate.parse(sc.nextLine());
                    pressing.lister(nom, tel, dateDeb, dateFin);
                }
                
                case 0 -> System.out.println("Au revoir !");
                
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);
        
        //Sauvegarde avant de quitter
        pressing.versFichierClients();
        pressing.versFichierDepots();
        System.out.println("Clients et depots sauvegardes dans les fichiers texte.");
    
    }
    
}
