package org.fiche1;

import java.util.Objects;

public class Voiture {
    private String numero;
    private String marque, kilometrage, typeCarbu, couleur;

    public Voiture(String numero, String marque, String kilometrage, String typeCarbu, String couleur) {
        this.numero = numero;
        this.marque = marque;
        this.kilometrage = kilometrage;
        this.typeCarbu = typeCarbu;
        this.couleur = couleur;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getKilometrage() {
        return kilometrage;
    }

    public void setKilometrage(String kilometrage) {
        this.kilometrage = kilometrage;
    }

    public String getTypeCarbu() {
        return typeCarbu;
    }

    public void setTypeCarbu(String typeCarbu) {
        this.typeCarbu = typeCarbu;
    }

    public String getCouleur() {
        return couleur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    @Override
    public String toString() {
        return "Voiture{" +
                "numero='" + numero + '\'' +
                ", marque='" + marque + '\'' +
                ", kilometrage='" + kilometrage + '\'' +
                ", typeCarbu='" + typeCarbu + '\'' +
                ", couleur='" + couleur + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Voiture voiture)) return false;
        Voiture v = (Voiture) o;
        return this.numero.equals( v.numero) && this.marque.equals(v.marque);
    }


}
