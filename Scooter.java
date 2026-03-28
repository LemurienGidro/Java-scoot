//La classe Scooter représente un scooter avec ses caractéristiques

public class Scooter {
    //on met les classes scooter en privée pour ne pas qu'elles soient utilisées en dehors de la classe scooter
    // Identifiant unique du scooter
    private int id;
    private String modele; //marque de moto
    private double kilometrage;
    private boolean enService; //donne l'etat donc si la moto peut etre en service ou non
    private boolean disponible;

    //Constructeur pour créer un scooter à partir de son identifiant et modèle.
    
    public Scooter(int id, String modele) {
        this.id = id;
        this.modele = modele;
        this.kilometrage = 0;
        this.enService = true;
        this.disponible = true;
    }

    // get permet de recuperer l'attribut d'une classe si on veut l'utiliser a l'exterieur pour les affichage sur le terminal
    public int getId() {
        return id;
    }
    public String getModele() {
        return modele;
    }
    public double getKilometrage() {
        return kilometrage;
    }
    public boolean isEnService() {
        return enService;
    }
    public boolean isDisponible() {
        return disponible;
    }

    //Ajouter des kilomètres au kilométrage total du scooter
    
    public void ajouterKilometrage(double km) {
        // On n'ajoute le kilométrage que si la valeur km est positive
        if (km > 0) {
            this.kilometrage += km;
        }
    }

    /**
     * Change l'état de service du scooter
     * true si le scooter est en    état de marche, false s'il est en panne ou non
     * va servir quand on voudra reparer le scooter en cas de paanne
     */
    public void changerEtat(boolean nouveauEtat) {
        this.enService = nouveauEtat;
    }
    public void signalerPanne() {
    this.enService = false;
    this.disponible = false;
}

public void reparer() {
    this.enService = true;
    this.disponible = true;
}



     
    public void setDisponible(boolean dispo) {
        this.disponible = dispo;
    }


     
    @Override //on utilise deja une fonction similaire dans client, on met le meme nom car elles utilisent le meme principe d'affichage
    //affichage des parametre du scooter pour le terminal.
    public String toString() {
        return "Scooter{" +
                "id=" + id +
                ", modele='" + modele + '\'' +
                ", kilometrage=" + kilometrage +
                ", enService=" + enService +
                ", disponible=" + disponible +
                '}';
    }
}
