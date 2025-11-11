package org.fiche1;
import java.time.LocalDate;
import java.time.Period;
public class ExoaplliCH1 {

        private String matricule;
        private String nom;
        private LocalDate dateNaissance;
        private LocalDate dateEmbauche;

        // Constructeur
        public ExoaplliCH1(String matricule, String nom, LocalDate dateNaissance, LocalDate dateEmbauche) {
            this.matricule = matricule;
            this.nom = nom;
            this.dateNaissance = dateNaissance;
            this.dateEmbauche = dateEmbauche;
        }

        // Méthode calcul âge
        public int getAge() {
            return Period.between(dateNaissance, LocalDate.now()).getYears();
        }

        // Méthode calcul ancienneté
        public int getAnciennete() {
            Period period = Period.between(dateEmbauche,LocalDate.now());
            return period.getYears();
        }

        // Affichage
        @Override
        public String toString() {
            return "Employe : " + nom + " (" + matricule + ")";
        }
    }


