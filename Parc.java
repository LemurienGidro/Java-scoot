//La classe Parc gère une liste) de scooters.

import java.util.ArrayList;
import java.util.List;
//le but va etre de créer une liste d'objet qui sera afficher lorsque l'admin demandera de voir le parc

public class Parc {
    // declaration de la iste objet scooters géré par le parc
    private List<Scooter> scooters; //avec l'import de arraylist, on a des tableau beaucoup plus flexible et des possibilités de remove, add plus puissante

   
    public Parc() {
        scooters = new ArrayList<>(); //on initialise la liste mais encore vide
    }

    //Ajoute un scooter dans la liste du parc.
    
    public void ajouterScooter(Scooter objetScooter) {
        // Ajoute le scooter à la liste
        scooters.add(objetScooter); //ajout simple 
    }


    public Scooter getScooterById(int id) {
    for (int i = 0; i < scooters.size(); i++) {
        Scooter scooter = scooters.get(i);
        if (scooter.getId() == id) {
            return scooter;
        }
    }
    return null;  //Aucun scooter trouvé avec cet id
}


    //donne le nombre de scooter
    public int nombreScootersDispo() {
    int count = 0;

    for (int i = 0; i < scooters.size(); i++) {
        Scooter scooter = scooters.get(i);
        if (scooter.isDisponible() && scooter.isEnService()) {
            count++;
        }
    }

    return count;
}


    //Calcule le kilométrage moyen de tous les scooters du parc

    public double kilometrageMoyen() {
    if (scooters.isEmpty()) return 0;

    double total = 0;
    for (int i = 0; i < scooters.size(); i++) {
        Scooter s = scooters.get(i);
        total += s.getKilometrage();
    }

    return total / scooters.size();
}


    //Retourne la liste complète des scooters du parc
    public List<Scooter> getScooters() {
        return scooters;
    }

    public List<Scooter> getScootersEnPanne() {
    List<Scooter> enPanne = new ArrayList<>();
    for (Scooter s : scooters) {
        if (!s.isEnService()) {
            enPanne.add(s);
        }
    }
    return enPanne;
}


    //Retire (supprime) un scooter du parc à partir de son identifiant le retrait est possible que si le scooter n'est pas actuellement loué.
    
    public boolean retirerScooter(int id) {
        //Si on trouve un scooter avec l'ID donné, on le retire de la liste
        for (int i = 0; i < scooters.size(); i++) {
            if (scooters.get(i).getId() == id) { //l'id est pas présent si le scooter est loué
                // Retrait du scooter de la liste
                scooters.remove(i);
                return true;
            }
        }
        return false;
    }
}
