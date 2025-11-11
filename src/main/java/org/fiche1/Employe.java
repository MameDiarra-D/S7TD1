package org.fiche1;

import java.time.LocalDate;
import java.util.Date;

public class Employe {
    private String matricule,nom;
    private double salaire;
    private LocalDate dateEmbauche;

    public Employe(String matricule, String nom, double salaire, LocalDate dateEmbauche) {
        this.matricule = matricule;
        this.nom = nom;
        this.salaire = salaire;
        this.dateEmbauche = dateEmbauche;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getSalaire() {
        return salaire;
    }

    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }

    public LocalDate getDateEmbauche() {
        return dateEmbauche;
    }

    public void setDateEmbauche(LocalDate dateEmbauche) {
        this.dateEmbauche = dateEmbauche;
    }

    @Override
    public String toString() {
        return "Employe{" +
                "matricule='" + matricule + '\'' +
                ", nom='" + nom + '\'' +
                ", salaire=" + salaire +
                ", dateEmbauche=" + dateEmbauche +
                '}';
    }
}
