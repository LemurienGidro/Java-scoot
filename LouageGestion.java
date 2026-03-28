//Gère les opérations de location de scooters

import java.util.ArrayList;
import java.util.List;

public class LouageGestion {
    //Le parc contenant tous les scooters
    private Parc parc;
    //La liste des clients enregistré
    private List<Client> clients;

    //Constructeur de la classe de gestion de location
    
    public LouageGestion() {
        //Création d'un nouveau parc de scooters vide
        this.parc = new Parc();

        this.clients = new ArrayList<>();
    }

    // Inscription ou ajout d'un nouveau clien dans le système
    
    public void ajouterClient(Client client) {
        //Ajout du client à la liste des clients
        clients.add(client);
    }

    // Recherche un client par son identifiant.
     
    private Client trouverClient(int idClient) {
    for (int i = 0; i < clients.size(); i++) {
        Client c = clients.get(i);
        if (c.getIdClient() == idClient) {
            return c;
        }
    }

    // Aucun client trouvé avec l'id donc
    return null;
}


    //en premier Cas d'utilisation-> louer un scoote"
    public boolean louerScooter(int idClient, int idScooter) {
        // Échec si le client n'existe pas
        Client client = trouverClient(idClient);
        if (client == null) {
            System.out.println("Client inconnu !");
            return false;  // échec : client non trouvé
        }
        // Échec si le client a déjà un scooter en location
        if (client.aUnScooterEnLocation()) {
            System.out.println("Ce client a déjà un scooter en location.");
            return false;  // échec : déjà en location
        }
      Scooter scooter = parc.getScooterById(idScooter);
        if (scooter == null) {
            System.out.println("Scooter introuvable !");
            return false;
        }
     if (scooter.isDisponible()==false) {
            System.out.println("Scooter déjà loué ou indisponible.");
            return false;
        }
        if (scooter.isEnService()==false) {
            System.out.println("Scooter en panne, ne peut pas être loué.");
            return false;
        }
        // Toutes les conditions sont remplies alors on peut effectuer la location
        scooter.setDisponible(false);
        client.attribuerScooter(scooter);
        System.out.println("Location réussie : le client " + client.getNom() 
                           + " a loué le scooter " + scooter.getId());
        return true;
        //si le code passe pas un if, il retourne false ne run pas la suite
    }

    // 2eme Cas  retourner un scooter
    
    public boolean retourScooter(int idClient, int kilometresParcourus) {
        Client client = trouverClient(idClient);
        if (client == null) {
            System.out.println("Client inconnu !");
            return false;
        }
        if (!client.aUnScooterEnLocation()) {
            System.out.println("Ce client n'a pas de scooter en location.");
            return false;
        }
        Scooter scooter = client.getScooterLoue();
        //ajouter les kilomètres parcourus pendant la location au compteur du scooter
        scooter.ajouterKilometrage(kilometresParcourus);
        //Marquer le scooter comme disponible à nouveau (puisqu'il est rendu)
        scooter.setDisponible(true);
        //Dissocier le scooter du client (le client n'a plus de scooter loué)
        client.libererScooter();
        //afficher un message de confirmation du retour
        System.out.println("Retour effectué : scooter " + scooter.getId() 
                           + " rendu par le client " + client.getNom());
        return true;
    }

    // MAJ

    public boolean miseAJourKilometrage(int idScooter, int km) {
        //erruer si le scooter n'existe pas
        Scooter scooter = parc.getScooterById(idScooter);
        if (scooter == null) {
            return false;
        }
        // Ajoute les kilomètres spécifiés au scooter
        scooter.ajouterKilometrage(km);
        return true;
    }

    public void ajouterScooter(Scooter scooter) {
        // Appelle la méthode du parc pour ajouter le scooter
        parc.ajouterScooter(scooter);
    }

    public boolean retirerScooter(int idScooter) {
        Scooter scooter = parc.getScooterById(idScooter);
        if (scooter == null) {
            System.out.println("Scooter introuvable.");
            return false;
        }
        //verificaiton que le scooter est actuellement loué (donc pas disponible pour retrait)
        if (scooter.isDisponible()==false) {
            System.out.println("Impossible de retirer : le scooter est actuellement loué.");
            return false;
        }
        parc.retirerScooter(idScooter);
        System.out.println("Scooter " + idScooter + " a été retiré du parc.");
        return true;
    }

    public void reparerScooter(int idScooter) {
    Scooter s = parc.getScooterById(idScooter);
    if (s != null && !s.isEnService()) {
        s.reparer();
        System.out.println("Le scooter a été réparé avec succès.");
    } else {
        System.out.println("Scooter introuvable ou déjà en service.");
    }
}


    //Accès au parc de scooters (par exemple pour obtenir la liste des scooters)
    
    public Parc getParc() {
        return parc;
    }

    public List<Client> getClients() {
        return clients;
    }
}
