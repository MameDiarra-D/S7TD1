package org.fiche1;

import java.util.HashMap;

public class GestionParking {
    public static void main(String[] args) {
        // Création du parking avec une capacité de 5 places
        Parking parking = new Parking(5, new HashMap<>());

        // Création de quelques voitures
        Voiture v1 = new Voiture("AA123BB", "Toyota", "120000", "Essence", "Noire");
        Voiture v2 = new Voiture("CC456DD", "Peugeot", "80000", "Diesel", "Grise");
        Voiture v3 = new Voiture("EE789FF", "Renault", "60000", "Essence", "Rouge");

        try {
            // Garer les voitures
            parking.garer(v1, 1);
            parking.garer(v2, 2);
            parking.garer(v3, 3);
            // Afficher l'état du parking
            System.out.println("=== Liste des voitures garées ===");
            parking.afficher();

            // Retirer une voiture
            System.out.println("\nRetrait de la voiture à la place 2...");
            parking.retirer(3);

            System.out.println("\nla place occupee par :...");
            parking.placeOccupee("AA123BB");


        } catch (PlaceInexistanteException | PlaceOccupeeException | PlaceNonOccupeeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        // Afficher à nouveau
        System.out.println("\n=== État du parking après retrait ===");
        parking.afficher();
    }
}
