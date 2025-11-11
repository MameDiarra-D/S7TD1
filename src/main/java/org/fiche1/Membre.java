package org.fiche1;

import java.util.Objects;

public class Membre {
    private String identifiant;
    private String nom, profession, sexe;
    private String tel;

    public Membre() {
    }


    public Membre(String identifiant, String nom, String profession, String sexe, String tel) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.profession = profession;
        this.sexe = sexe;
        this.tel = tel;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getProfession() {
        return profession;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    @Override
    public String toString() {
        return "Membre{" +
                "identifiant=" + identifiant +
                ", nom='" + nom + '\'' +
                ", profession='" + profession + '\'' +
                ", sexe='" + sexe + '\'' +
                ", tel='" + tel + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Membre membre = (Membre) o;
        return identifiant.equals( membre.identifiant);
    }


}
