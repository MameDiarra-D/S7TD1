package org.fiche1;

public class TestClub {
    public static void main(String[] args) {
        Club club = new Club();

        try {
            Membre m1 = new Membre("M01", "Diallo", "Étudiant", "Homme", "77112233");
            Membre m2 = new Membre("M02", "Sow", "Professeur", "Femme", "77889900");

            club.ajouter(m1);
            club.ajouter(m2);

            club.afficher();

            // Tentative d’ajout avec un identifiant déjà existant
            Membre m3 = new Membre("M01", "Ba", "Informaticien", "Homme", "77553322");
            club.ajouter(m3);

        } catch (IdentifiantExistantException e) {
            System.out.println(" Erreur : " + e.getMessage());
        }

        try {
            club.modifier("M02");
            club.modifier("M10");
            club.supprimer("M10");
        } catch (InexistantMembreException e) {
            System.out.println(" Erreur : " + e.getMessage());
        }

        club.afficher();
    }
}
