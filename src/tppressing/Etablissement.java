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
import java.util.Scanner;

public class Etablissement {
    
    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs;
    private static final int MAX_CLIENTS=100;
    private static final int MAX_DEPOTS=100;
    private Scanner sc;   // pour les saisies au clavier (un seul Scanner pour toute la classe)
    
    
    public Etablissement (String nom, double[][] tabTarifs){
        this.nom=nom;
        this.tabTarifs=tabTarifs;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
        this.nbreClients = 0;
        this.nbreDepots = 0;
        this.sc = new Scanner(System.in);
    }
    
    
    // Affiche le tableau des tarifs : 4 lignes (phases) x 3 colonnes (catégories)
    public void afficher () {
        String[] phases = {"lavage   ", "sechage  ", "detachage", "repassage"};
        System.out.println("Etablissement : " + nom);
        System.out.println("              A      B      C");
        for (int i = 0; i < 4; i++) {
            System.out.print(phases[i] + " : ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tabTarifs[i][j] + "   ");
            }
            System.out.println();
        }
    }
    
    public Client ajouter(String nom, String tel) {
        if (nbreClients >= MAX_CLIENTS) {
            return null; 
        }
        Client nouveau = new Client(nom, tel);
        int pos = nbreClients;
        while (pos > 0 && tabClients[pos - 1].placerApres(nouveau)) {
            tabClients[pos] = tabClients[pos - 1];
            pos--;
        }
        tabClients[pos] = nouveau;
        nbreClients++;
        return nouveau;
    }


    public Client ajouter(String nom, String tel, String email) {
        if (nbreClients >= MAX_CLIENTS) {
            return null;
        }
        Client nouveau = new Client(nom, tel, email);
        int pos = nbreClients;
        while (pos > 0 && tabClients[pos - 1].placerApres(nouveau)) {
            tabClients[pos] = tabClients[pos - 1];
            pos--;
        }

        tabClients[pos] = nouveau;
        nbreClients++;
        return nouveau;
    }


    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            Client courant = tabClients[i];
            int cmpNom = courant.getNom().compareTo(nom);

            if (cmpNom == 0) {
                int cmpTel = courant.getTel().compareTo(tel);
                if (cmpTel == 0) {
                    return courant;
                }
                if (cmpTel > 0) {
                    return null;
                }
            } 
            else if (cmpNom > 0) {
                return null;
            }
        }
        return null;
    }
    
    
    // Méthode commune : calcule le prix, crée le dépôt (numéro et date automatiques)
    // et l'ajoute à la fin du tableau. La date du jour étant toujours la plus récente,
    // le tableau reste trié du plus ancien au plus récent.
    private double ajouterDepot(Client client, Prestation prest) {
        if (nbreDepots >= MAX_DEPOTS) {
            return -1;
        }
        double prix = prest.nettoyage(tabTarifs);
        prix = (int) (prix * 100 + 0.5) / 100.0;   // arrondi au centime (évite 28.999999...)
        tabDepots[nbreDepots] = new Depot(nbreDepots + 1, client, prest, prix, LocalDateTime.now());
        nbreDepots++;
        return prix;
    }
    
    // Dépôt pour une prestation express
    public double ajouter(Client client, char categorie, boolean repassage) {
        return ajouterDepot(client, new PrestationExpress(categorie, repassage));
    }
    
    // Dépôt pour une prestation standard
    public double ajouter(Client client, char categorie) {
        return ajouterDepot(client, new PrestationStandard(categorie));
    }
    
    // Dépôt pour une prestation intensive
    public double ajouter(Client client, char categorie, int typeTache) {
        return ajouterDepot(client, new PrestationIntensive(categorie, typeTache));
    }


    // Saisie d'une catégorie : on redemande tant que ce n'est pas A, B ou C
    private char saisirCategorie() {
        String ch;
        do {
            System.out.println("Categorie du vetement (A, B ou C) : ");
            ch = sc.nextLine();
        } while (!(ch.equals("A") || ch.equals("B") || ch.equals("C")));
        return ch.charAt(0);
    }
    

    // Enregistre le dépôt d'un ou plusieurs vêtements d'un client
    public void deposer() {
        System.out.println("Nom du client : ");
        String nomC = sc.nextLine();
        System.out.println("Numero de telephone : ");
        String tel = sc.nextLine();
        
        // Recherche du client, ajout s'il est nouveau
        Client client = rechercher(nomC, tel);
        if (client == null) {
            System.out.println("Nouveau client. Email (laisser vide si aucun) : ");
            String email = sc.nextLine();
            if (email.isBlank()) {
                client = ajouter(nomC, tel);
            } else {
                client = ajouter(nomC, tel, email);
            }
        }
        if (client == null) {
            System.out.println("Impossible d'ajouter le client (tableau plein).");
            return;
        }
        
        int choix;
        do {
            System.out.println("Type de prestation : 1 = express, 2 = standard, 3 = intensive, 0 = fin");
            choix = sc.nextInt();
            sc.nextLine();   // vide la fin de ligne laissée par nextInt
            
            if (choix >= 1 && choix <= 3) {
                System.out.println("Categorie du vetement (A, B ou C) : ");
                char categorie = sc.nextLine().charAt(0);
                double prix = 0;
                
                switch (choix) {
                    case 1 -> {
                        System.out.println("Repassage ? (o/n) : ");
                        char rep = sc.nextLine().charAt(0);
                        prix = ajouter(client, categorie, rep == 'o');
                    }
                    case 2 -> prix = ajouter(client, categorie);
                    case 3 -> {
                        System.out.println("Type de tache (1 : sueur, 2 : vin, 3 : graisse, 4 : encre) : ");
                        int typeTache = sc.nextInt();
                        sc.nextLine();
                        prix = ajouter(client, categorie, typeTache);
                    }
                }
                
                if (prix < 0) {
                    System.out.println("Impossible d'ajouter le depot (tableau plein).");
                } else {
                    System.out.println("Prix de la prestation : " + prix + " euros");
                }
            }
        } while (choix != 0);
    }
    
    // Enregistre la récupération des vêtements d'un client
    public void retirer() {
        System.out.println("Nom du client : ");
        String nomC = sc.nextLine();
        System.out.println("Numero de telephone : ");
        String tel = sc.nextLine();
        
        Client client = rechercher(nomC, tel);
        if (client == null) {
            System.out.println("Client inconnu.");
            return;
        }
        
        // Les vêtements à récupérer sont ceux du client qui n'ont pas encore de date de retrait
        int nb = 0;
        System.out.println("Vetements a recuperer :");
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getClient() == client && tabDepots[i].getDateR() == null) {
                System.out.println(tabDepots[i]);
                tabDepots[i].retirer();
                nb++;
            }
        }
        
        if (nb == 0) {
            System.out.println("Aucun vetement a recuperer.");
        } else {
            System.out.println(nb + " vetement(s) recupere(s).");
        }
    }


    // Affiche tous les dépôts effectués à une date donnée
    public void lister(LocalDate dateD) {
        int nb = 0;
        for (int i = 0; i < nbreDepots; i++) {
            LocalDate jour = tabDepots[i].getDateD().toLocalDate();
            // même jour = ni avant, ni après
            if (!jour.isBefore(dateD) && !jour.isAfter(dateD)) {
                System.out.println(tabDepots[i]);
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("Aucun depot le " + dateD);
        }
    }
    
    // Affiche tous les dépôts d'un client entre deux dates (incluses)
    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        Client client = rechercher(nom, tel);
        if (client == null) {
            System.out.println("Client inconnu.");
            return;
        }
        int nb = 0;
        for (int i = 0; i < nbreDepots; i++) {
            LocalDate jour = tabDepots[i].getDateD().toLocalDate();
            if (tabDepots[i].getClient() == client && !jour.isBefore(dateDeb) && !jour.isAfter(dateFin)) {
                System.out.println(tabDepots[i]);
                nb++;
            }
        }
        if (nb == 0) {
            System.out.println("Aucun depot pour ce client entre le " + dateDeb + " et le " + dateFin);
        }
    }


}
