# TPPressing : gestion d'un pressing en Java

**Auteurs :** RENAUD Nathan / GIORZA William (groupe GA)
**Cours :** Conception et Programmation Objet, EPF

## Contexte

Ce projet a été réalisé pendant le TP « Gestion d'un pressing » du cours de Conception et Programmation Objet de l'EPF. Il s'agit d'un programme en console qui gère l'activité d'un pressing : ses clients, les vêtements déposés, le calcul du prix de chaque prestation et la récupération des vêtements.

Le TP comporte deux parties :
- **Partie 1** : modéliser les classes et gérer les clients et les dépôts en mémoire.
- **Partie 2** : sauvegarder les données dans des fichiers texte et les recharger.

Le développement a été suivi avec Git et GitHub. Un commit a été fait à chaque étape.

## Objectifs

- Appliquer l'**encapsulation** : attributs privés, accesseurs, constantes `static final`.
- Utiliser l'**héritage** : une classe mère `Prestation` et des sous-classes spécialisées.
- Exploiter le **polymorphisme** et la liaison dynamique pour calculer les prix.
- Manipuler des **tableaux d'objets** triés, avec insertion à la bonne place et recherche.
- Utiliser des **dates** (`LocalDate`, `LocalDateTime`) et des **fichiers texte** (`FileWriter`, `BufferedReader`).

## Fonctionnalités réalisées

Le menu principal propose les actions suivantes :

| Choix | Fonctionnalité |
|---|---|
| 1 | Afficher la grille des tarifs (4 phases × 3 catégories A, B, C) |
| 2 | Ajouter un client (nom, téléphone, email facultatif), sans doublon et en gardant le tableau trié par nom puis téléphone |
| 3 | Rechercher un client par nom et téléphone |
| 4 | Déposer un ou plusieurs vêtements, avec le calcul automatique du prix |
| 5 | Récupérer les vêtements d'un client (la date de retrait est enregistrée) |
| 6 | Lister les dépôts d'une date donnée |
| 7 | Lister les dépôts d'un client entre deux dates |
| 0 | Quitter en sauvegardant les clients et les dépôts |

**Les trois types de prestation :**
- **Express** : lavage et séchage, plus le repassage en option.
- **Standard** : lavage, séchage, détachage et repassage.
- **Intensive** : une prestation standard dont le lavage et le détachage sont majorés selon la tache (sueur +10 %, vin +20 %, graisse +30 %, encre +40 %).

**Sauvegarde (partie 2) :** les données sont rechargées au démarrage et écrites à la sortie dans deux fichiers :
- `clients.txt` : une ligne par client, au format `nom : tel` ou `nom : tel : email`.
- `depots.txt` : trois lignes par dépôt (numéro et dates, client, prestation et prix).

## Technologies utilisées

- **Langage :** Java (projet configuré pour le JDK 26)
- **IDE :** Apache NetBeans (projet Ant : `build.xml`, `nbproject/`)
- **Bibliothèques standard :** `java.time`, `java.util.Scanner`, `java.io`
- **Gestion de versions :** Git et GitHub

## Organisation du projet

```
TPPressing/
├── src/tppressing/
│   ├── TPPressing.java           # programme principal (menu)
│   ├── Etablissement.java        # le pressing : clients, dépôts, tarifs, fichiers
│   ├── Client.java
│   ├── Depot.java
│   ├── Prestation.java           # classe mère
│   ├── PrestationExpress.java
│   ├── PrestationStandard.java
│   └── PrestationIntensive.java  # hérite de PrestationStandard
├── clients.txt                   # données sauvegardées
├── depots.txt
├── build.xml, manifest.mf, nbproject/   # fichiers du projet NetBeans
└── README.md
```

## Lancer le programme

1. Ouvrir le dossier dans NetBeans avec *File → Open Project*.
2. Lancer le projet avec *Run*. La classe principale est `tppressing.TPPressing`.
3. Les fichiers `clients.txt` et `depots.txt` doivent se trouver à la racine du projet, qui sert de dossier d'exécution.
