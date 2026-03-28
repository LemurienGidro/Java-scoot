/**
 * Classe principale contenant le menu console pour gérer la location de scooters.
 * L'application propose un menu administrateur et un menu client,
 * permettant respectivement de gérer le parc de scooters et de réaliser des locations.
 */
import java.util.ArrayList;
import java.util.InputMismatchException; //pour les erreurs d'input et evité les crash lorsque ça se produit (fonction try/catch)
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    //Préparation pour lire l'entrée utilisateur depuis la console
    LouageGestion gestion = new LouageGestion(); // Création de l'objet de gestion de location (parc + clients)
        //demande à l'utilisateur s'il veut charger les données sauvegardées ou utiliser les scooters par défaut
        System.out.println("Souhaitez-vous charger les données sauvegardées ?");
        System.out.println("1 - Oui (restaurer depuis le fichier)");
        System.out.println("2 - Non (utiliser les scooters par défaut)");
        System.out.print("Choix : ");
        int choix = scanner.nextInt();

        if (choix == 1) {
            boolean ok = Sauvegarde.restaurer(gestion); //essaie de restaurer les données depuis le fichier
            if (!ok) {
                System.out.println("Aucune donnée trouvée. Démarrage avec un parc vide."); //si le fichier est vide ou absent
            } else {
                System.out.println("Données restaurées avec succès !"); //si les données ont bien été chargées
            }
        } else {
            //Initialisation du parc de scooters avec des données de départ 
            //on a la les scooter par defaut on pourra les retirer/ajouter dans le coté admin
            gestion.ajouterScooter(new Scooter(1, "Yamaha"));
            gestion.ajouterScooter(new Scooter(2, "Honda"));
            gestion.ajouterScooter(new Scooter(3, "Peugeot"));
            gestion.ajouterScooter(new Scooter(4, "Piaggio"));
            gestion.ajouterScooter(new Scooter(5, "Kymco"));
            //MAJ données initiales pour diversifier (kilométrage, état de service)
            gestion.getParc().getScooterById(1).ajouterKilometrage(120);
            gestion.getParc().getScooterById(2).ajouterKilometrage(45);
            gestion.getParc().getScooterById(3).ajouterKilometrage(300);
            //par exemple, on marque le scooter 5 comme étant en panne (non en service)
            gestion.getParc().getScooterById(5).changerEtat(false); // scooter 5 en panne
            // dpnc au depart (par defaut) tous les scooters sauf le 5 sont disponibles au départ
        }

        boolean running = true;
        while (running==true) {
            // orga du main menu
            //mon but est separer les options en fonction de ce j'estime appartenir à l'interface admin ou client
            System.out.println("\n=== Menu Principal ===");
            System.out.println("0 - Administrateur");
            System.out.println("1 - Client");
            System.out.println("2 - Quitter le programme");
            System.out.print("Votre choix: ");
            
            int choixPrincipal;
            try {
                //Lecture du choix principal de l'utilisateur (0, 1 ou 2)
                choixPrincipal = scanner.nextInt();
            } catch (InputMismatchException erreur) {
                //si l'utilisateur n'a pas entré un nombre valide
                scanner.nextLine(); // on met à blanc la saisie
                System.out.println("Veuillez entrer un nombre valide.");
                continue; //redemander le choix principal retour au debut de la boucle while jusqu'a qu'on fasse une bonne saisie
            }
            scanner.nextLine(); //consommer le reste de la ligne
            
            //Traiter le choix principal
            switch (choixPrincipal) {
                case 0:
                    //Mode Admin
                    System.out.print("Entrez le mot de passe administrateur (le mot de passe est SVT_INFO): ");
                    String mdp = scanner.nextLine();
                    if (mdp.equals("SVT_INFO")==false) {
                        //si Mot de passe incorrect, retourner au menu principal
                        System.out.println("Mot de passe incorrect. Retour au menu principal.");
                        break;
                    }
                    //une fois connecté, on entre dans le sous menu administrateur
                    boolean adminRunning = true; //crée une boucle infini
                    while (adminRunning==true) {
                        //afficher le menu du mode administrateur
                        System.out.println("\n** Mode Administrateur **");
                        System.out.println("1 - Voir l'état du parc (tous les scooters)");
                        System.out.println("2 - Voir les scooters loués et leurs locataires");
                        System.out.println("3 - Ajouter un nouveau scooter");
                        System.out.println("4 - Retirer un scooter");
                        System.out.println("5 - Réparer un scooter");
                        System.out.println("0 - Retour au menu principal");
                        System.out.print("Votre choix: ");
                         
                        int choixAdmin;
                        try {
                            //choix administrateur
                            choixAdmin = scanner.nextInt();
                        } catch (InputMismatchException erreur) {
                            //Entrée non numérique pour le menu admin
                            scanner.nextLine();
                            System.out.println("Veuillez entrer un nombre valide.");
                            continue; //redemande le choix admin
                        }
                        scanner.nextLine(); 
                         
                        switch (choixAdmin) {
                            case 1:
                                //Afficher tous les scooters avec leurs informations (disponibilité, kilométrage, statut de service)
                                System.out.println("\n-- État du parc de scooters --");
                                //arcourir la liste des scooters pour afficher leurs détails
                                for (Scooter scooter : gestion.getParc().getScooters()) { //boucle pour avoir tout les objets scooter du parc en affichage (pour chaque scooter du parc de scooter)
                                    //pour rendre plus compact le code et faire en sorte qu'il fasse moin de ligne, j'ai décidé
                                    //d'utiliser une declaration de condition et de boucle plus simplifié avec "?"en if et ":" en "else
                                    String etat = scooter.isEnService() ? "En service" : "En panne"; 
                                    String dispo = scooter.isDisponible() ? "Disponible" : "Loué";
                                    System.out.println("Scooter " + scooter.getId() + " (" + scooter.getModele() + ") : " +
                                            scooter.getKilometrage() + " km, " + etat + ", " + dispo);
                                }
                                //donner le nombre de scooter dispo ou non
                                int loues = 0;
                                int dispos = 0;
                                for (Scooter s : gestion.getParc().getScooters()) {
                                    if (s.isDisponible()) dispos++;
                                    else loues++;
                            
                                }

                                double kmMoyen = gestion.getParc().kilometrageMoyen();
                                System.out.println("Nombre de scooters loués : " + loues);
                                System.out.println("Nombre de scooters disponibles : " + dispos);
                                System.out.println("Kilométrage moyen des scooters : " + String.format("%.2f", kmMoyen) + " km");
                                break;//retour au menu admin direct apres avoir afficher les values
                            case 2:
                                //afficher les scooters loués avec le nom des clients + le kilométrage
                                System.out.println("\n-- Scooters loués et leurs locataires --");
                                boolean aucunLoue = true;
                                // Parcourir les clients pour trouver ceux qui ont un scooter loué
                                for (Client cli : gestion.getClients()) {
                                    if (cli.aUnScooterEnLocation()) {
                                        Scooter scoot = cli.getScooterLoue();
                                        System.out.println("Scooter " + scoot.getId() + " (" + scoot.getModele() + ") - " +
                                                scoot.getKilometrage() + " km - Loué par " + cli.getNom() +
                                                " (ID " + cli.getIdClient() + ", Tel " + cli.getTelephone() + ")");
                                        aucunLoue = false;
                                    }
                                }
                                if (aucunLoue==true) {
                                    System.out.println("Aucun scooter n'est actuellement loué.");
                                }
                                break;
                            case 3:
                                // ajouter un nouveau scooter
                                System.out.print("Entrez l'identifiant du nouveau scooter: ");
                                int newId;
                                try {
                                    newId = scanner.nextInt();
                                } catch (InputMismatchException erreur) {
                                    scanner.nextLine();
                                    System.out.println("Entrée invalide. Retour au menu administrateur.");
                                    break;
                                }
                                scanner.nextLine();
                                System.out.print("Entrez le modèle du scooter: ");
                                String newModel = scanner.nextLine();
                                System.out.print("Entrez le kilométrage initial: ");
                                double newKm;
                                try {
                                    newKm = scanner.nextDouble();
                                } catch (InputMismatchException erreur) {
                                    scanner.nextLine();
                                    System.out.println("Entrée invalide. Retour au menu administrateur.");
                                    break;
                                }
                                scanner.nextLine();
                                System.out.print("L'état du scooter (1 = en service, 0 = en panne): ");
                                int etatInput;
                                try {
                                    etatInput = scanner.nextInt();
                                } catch (InputMismatchException erreur) {
                                    scanner.nextLine();
                                    System.out.println("Entrée invalide. Retour au menu administrateur.");
                                    break;
                                }
                                scanner.nextLine();
                                System.out.print("La disponibilité du scooter (1 = disponible, 0 = loué): ");
                                int dispoInput;
                                try {
                                    dispoInput = scanner.nextInt();
                                } catch (InputMismatchException erreur) {
                                    scanner.nextLine();
                                    System.out.println("Entrée invalide. Retour au menu administrateur.");
                                    break;
                                }
                                scanner.nextLine();
                                // si l'identifiant existe déjà
                                if (gestion.getParc().getScooterById(newId) != null) {
                                    System.out.println("Un scooter avec cet identifiant existe déjà.");
                                    break;
                                }
                                // Créer et ajouter le nouvel objet scooter avec les valeurs entrer precedemment 
                                Scooter nouveau = new Scooter(newId, newModel);
                                if (newKm > 0) {
                                    nouveau.ajouterKilometrage(newKm);
                                }
                                if (etatInput==0) {
                                    nouveau.changerEtat(false);
                                }
                                if (dispoInput== 0) {
                                    nouveau.setDisponible(false);
                                }
                                gestion.ajouterScooter(nouveau);
                                System.out.println("Scooter "+newId+ " ajouté au parc.");
                                break;
                            case 4:
                                // Retirer un scooter
                                System.out.print("Entrez l'identifiant du scooter à retirer: ");
                                int idRet;
                                try {
                                    idRet = scanner.nextInt();
                                } catch (InputMismatchException e) {
                                    scanner.nextLine();
                                    System.out.println("Entrée invalide. Retour au menu administrateur.");
                                    break;
                                }
                                scanner.nextLine();
                                gestion.retirerScooter(idRet);
                                break;
                            case 0:
                                adminRunning = false;
                                break; //reoture au menu principal
                            default:
                                System.out.println("Veuillez choisir une option valide (0, 1, 2, 3 ou 4).");

                                break;
                            case 5:
                                List<Scooter> scootersEnPanne = gestion.getParc().getScootersEnPanne();
                                if (scootersEnPanne.isEmpty()) {
                                    System.out.println("Aucun scooter en panne.");
                                } else {
                                    System.out.println("Scooters en panne :");
                                    for (Scooter s : scootersEnPanne) {
                                        System.out.println("ID: " + s.getId() + ", Modèle: " + s.getModele());
                                    }
                                    System.out.print("Entrez l'ID du scooter à réparer : ");
                                    int idReparer = scanner.nextInt();
                                    gestion.reparerScooter(idReparer);
                                }
                                 break;

                        }
                    }
                    break;




            case 1:
                // identificaiton
                System.out.print("Entrez votre nom: ");
                String nomClient = scanner.nextLine();
                System.out.print("Entrez un identifiant (nombre): ");
                int idClient;
                try {
                    idClient = scanner.nextInt();
                } catch (InputMismatchException erreur) {
                    scanner.nextLine();
                    System.out.println("Identifiant invalide. Retour au menu principal.");
                    break;
                }
                scanner.nextLine(); // consommer le retour ligne

                System.out.print("Entrez votre numéro de téléphone: ");
                String telClient = scanner.nextLine();

                // Vérifier l'existence ou créer un nouveau client
                Client client = null;
                for (Client c : gestion.getClients()) {
                    if (c.getIdClient() == idClient) {
                        client = c;
                        break;
                    }
                }

                if (client != null && (!client.getNom().equals(nomClient) || !client.getTelephone().equals(telClient))) {
                    System.out.println("Identifiant déjà utilisé pour un autre client. Création refusée.");
                    break;
                }

    if (client == null) {
        client = new Client(idClient, nomClient, telClient);
        gestion.ajouterClient(client);
    }

    // menu client
    boolean clientRunning = true;
    while (clientRunning) {
        System.out.println("\nBonjour, " + nomClient + " ! (client)");
        System.out.println("1 - Louer un scooter");
        System.out.println("2 - Rendre un scooter");
        System.out.println("0 - Retour au menu principal");
        System.out.print("Votre choix: ");

        int choixClient;
        try {
            choixClient = scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println("Choix invalide. Veuillez entrer un nombre.");
            continue;
        }
        scanner.nextLine();

        switch (choixClient) {
            case 1:
                if (client.aUnScooterEnLocation()) {
                    System.out.println("Vous avez déjà un scooter en location.");
                    break;
                }

                List<Scooter> scootersDispo = new ArrayList<>();
                for (Scooter s : gestion.getParc().getScooters()) {
                    if (s.isDisponible() && s.isEnService()) {
                        scootersDispo.add(s);
                    }
                }

                if (scootersDispo.isEmpty()) {
                    System.out.println("Aucun scooter disponible actuellement.");
                    break;
                }

                System.out.println("\nScooters disponibles :");
                for (int i = 0; i < scootersDispo.size(); i++) {
                    Scooter s = scootersDispo.get(i);
                    System.out.println((i + 1) + " - Scooter " + s.getId() + " (" + s.getModele() + ", " +
                            s.getKilometrage() + " km, " +
                            (s.isEnService() ? "En service" : "En panne") + ")");
                }

                System.out.print("Entrez le numéro du scooter à louer: ");
                int numeroScoot;
                try {
                    numeroScoot = scanner.nextInt();
                } catch (InputMismatchException erreur) {
                    scanner.nextLine();
                    System.out.println("Entrée invalide. Retour au menu client.");
                    continue;
                }
                scanner.nextLine();

                if (numeroScoot < 1 || numeroScoot > scootersDispo.size()) {
                    System.out.println("Numéro invalide. Retour au menu client.");
                    continue;
                }

                Scooter scooterChoisi = scootersDispo.get(numeroScoot - 1);
                gestion.louerScooter(idClient, scooterChoisi.getId());
                System.out.println("Scooter loué avec succès !");
                break;

            case 2:
                if (!client.aUnScooterEnLocation()) {
                    System.out.println("Vous n'avez pas de scooter en location.");
                    break;
                }

                Scooter scootARendre = client.getScooterLoue();
                System.out.print("Entrez le kilométrage actuel (départ : " + scootARendre.getKilometrage() + " km) : ");
                int kmRetour;
                try {
                    kmRetour = scanner.nextInt();
                } catch (InputMismatchException e) {
                    scanner.nextLine();
                    System.out.println("Entrée invalide. Retour au menu client.");
                    continue;
                }
                scanner.nextLine(); 

                if (kmRetour < scootARendre.getKilometrage()) {
                    System.out.println("Kilométrage incohérent. Retour annulé.");
                    break;
                }

            
                System.out.print("Le scooter est-il en panne ? (1 = oui, 0 = non) : ");
                int panne = scanner.nextInt();
                scanner.nextLine();
                if (panne == 1) {
                    scootARendre.signalerPanne();
                }

                int kmParcourus = kmRetour - (int) scootARendre.getKilometrage();
                gestion.retourScooter(idClient, kmParcourus);
                System.out.println("Scooter rendu avec succès !");

                        case 0:
                            clientRunning = false; //sorti du menu client
                            break;

                        default:
                            System.out.println("Choix invalide. Veuillez réessayer.");
                    }
                }
                break;

                case 2:
                    //on quitte le programme avec une sauvegarde
                    Sauvegarde.sauvegarder(gestion);
                    System.out.println("Fermeture du programme.");
                    running = false;
                    break;


                    //bonne saisie mais pas de switch case correspondant
                default:
                    System.out.println("Veuillez choisir 0, 1 ou 2.");
                    break;
            }
        }
        
        scanner.close(); 
    }
}
