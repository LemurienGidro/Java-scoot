//importe les classes pour lire et écrire dans les fichiers (File, FileWriter, PrintWriter, etc.)
import java.io.*;
import java.util.*;

public class Sauvegarde {
    private static final String FICHIER = "donnees.txt"; //nom du fichier dans lequel on enregistre les données

    public static void sauvegarder(LouageGestion gestion) {
        try {
            PrintWriter w = new PrintWriter(new FileWriter(FICHIER)); //ouverture du fichier pour l'écriture

            w.println("SCOOTERS"); //on previen que les lignes suivantes concernent les scooters
            for (Scooter s : gestion.getParc().getScooters()) {
                //on écrit les données du scooter sous forme de texte séparé par des virgules
                w.println(s.getId() + "," + s.getModele() + "," + s.getKilometrage() + "," + s.isEnService() + "," + s.isDisponible());
            }

            w.println("CLIENTS"); //ensuite on passe à la liste des clients
            for (Client c : gestion.getClients()) {
                //si le client a un scooter loué, on enregistre son identifiant, sinon -1
                int idScoot = c.getScooterLoue() != null ? c.getScooterLoue().getId() : -1;
                w.println(c.getIdClient() + "," + c.getNom() + "," + c.getTelephone() + "," + idScoot);
            }

            w.close(); //fermeture du fichier après écriture
        } catch (IOException erreur) {
            //en cas d'erreur pendant la sauvegarde on affiche un message
            System.out.println("Problème pendant la sauvegarde : " + erreur.getMessage());
        }
    }

    public static boolean restaurer(LouageGestion gestion) {
        File f = new File(FICHIER); //on prépare le fichier à lire
        if (!f.exists()) return false; //si le fichier n'existe pas on ne fait rien

        boolean donneesChargees = false; //permet de savoir si on a bien restauré au moins une donnée

        try {
            BufferedReader r = new BufferedReader(new FileReader(f)); //ouverture du fichier en lecture
            String l;
            boolean scoot = false, cli = false; //indicateurs pour savoir ce qu'on est en train de lire
            Map<Integer, Scooter> mapScoots = new HashMap<>(); //permet d'associer les clients aux scooters

            while ((l = r.readLine()) != null) { //lecture ligne par ligne
                if (l.equals("SCOOTERS")) { scoot = true; cli = false; continue; } //début de la section scooters
                if (l.equals("CLIENTS")) { scoot = false; cli = true; continue; } //début de la section clients

                if (scoot) {
                    String[] p = l.split(","); //découpage des données du scooter
                    int id = Integer.parseInt(p[0]);
                    Scooter s = new Scooter(id, p[1]); //reconstitution du scooter
                    s.ajouterKilometrage(Double.parseDouble(p[2]));
                    s.changerEtat(Boolean.parseBoolean(p[3]));
                    s.setDisponible(Boolean.parseBoolean(p[4]));
                    gestion.ajouterScooter(s);
                    mapScoots.put(id, s); //sauvegarde temporaire pour lier au client ensuite
                    donneesChargees = true;
                }
                if (cli) {
                    String[] p = l.split(",");
                    Client c = new Client(Integer.parseInt(p[0]), p[1], p[2]);
                    int idS = Integer.parseInt(p[3]);
                    if (idS != -1) { //le client avait un scooter loué
                        Scooter sLoue = mapScoots.get(idS); //on retrouve le scooter à partir de son identifiant
                        c.attribuerScooter(sLoue);
                        sLoue.setDisponible(false); //on précise que le scooter est actuellement loué
                    }
                    gestion.ajouterClient(c);
                    donneesChargees = true;
                }
            }
            r.close(); 
        } catch (IOException erreur) {
            System.out.println("Erreur lors de la restauration : " + erreur.getMessage()); //affichage d'une erreur si besoin
        }

        return donneesChargees;
    }
}
