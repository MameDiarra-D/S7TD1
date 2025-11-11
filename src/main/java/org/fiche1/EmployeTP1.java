package org.fiche1;

import java.util.Objects;

public class EmployeTP1 {
    private String prenom,nom;
    private String fonction;
    private Civilite civilite;

    public EmployeTP1(String prenom, String nom, String fonction) {
        this.prenom = prenom;
        this.nom = nom;
        this.fonction = fonction;
        this.civilite=civilite;
    }

    public EmployeTP1(Civilite civilite,String prenom, String nom, String fonction) {
        this(nom,prenom,fonction);
        this.civilite = civilite;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNom() {
        return nom;
    }

    public String getFonction() {
        return fonction;
    }

    public Civilite getCivilite() {
        return civilite;
    }

    public void setCivilite(Civilite civilite) {
        this.civilite = civilite;
    }

    @Override
    public String toString() {
        String s="";
        s="{" +
                "prenom='" + prenom + '\'' +
                ", nom='" + nom + '\'' +
                ", fonction='" + fonction + '\'' +
                '}';
        switch (civilite){
            case MR -> s="M."+s;
            case MME ->s="MME"+s;
            case MLLE -> s="MLLE"+s;
        }
        return s;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof EmployeTP1 that))
            return false;
        EmployeTP1 employeTP1 = (EmployeTP1) o;
        return this.prenom.equals(employeTP1.prenom) && this.nom.equals(employeTP1.nom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(prenom, nom, fonction, civilite);
    }
}
