// La classe Client représente une personne inscrite au service de location.
public class Client {
    //Attributs privés du client
    //identifiant unique du client
    private int idClient;
    private String nom;
    private String telephone;
   
    private Scooter scooterLoue;  //le scooter actuellement loué par le client (null si aucun)

    //Constructeur pour créer un nouveau client avec son identifiant, son nom et son téléphone
    public Client(int idClient, String nom, String telephone) {
        this.idClient = idClient;
        this.nom = nom;
        this.telephone = telephone;
        this.scooterLoue = null;
    }

//get pour afficher les futurs infos dans le terminal
    // Getter pour l'identifiant du client
    public int getIdClient() { 
        return idClient; }
    public String getNom() { 
        return nom; }

    public String getTelephone() { 
        return telephone; }

    // Getter pour le scooter actuellement loué par le client (peut être null)
    public Scooter getScooterLoue() { 
        return scooterLoue; } //ça donnera toute les info du scooter

   
    public boolean aUnScooterEnLocation() {
    if (scooterLoue != null) {
        return true;
    } else {
        return false;
    }
}


    
    void attribuerScooter(Scooter nomObjetScooter) {
        // Associe un scooter au client (lors d'une location)
        this.scooterLoue = nomObjetScooter; //change la valeur null si le client à louer
    }

    void libererScooter() {
        // Retire l'association du scooter (lors d'un retour)
        this.scooterLoue = null;
    }

    
    @Override
    public String toString() {
        return "Client[" + idClient + " : " + nom 
            + (scooterLoue != null ? (", loue " + scooterLoue.getId()) : ", aucun scooter loué") + "]";
    }
}
