package org.fiche1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.*;
public class GestionEmploye {
    List<Employe> employes = new ArrayList<>();

    public void enregistrer(Employe e) {
        employes.add(e);
    }

    public List<Employe> embaucherAuneDate(Date date){
        List<Employe> emplEmboucher = new ArrayList<>();
       for (Employe e : employes){
            if(e.getDateEmbauche().equals(date))
                emplEmboucher.add(e);
        }
        return emplEmboucher;
    }

        public List<Employe> embaucherAvantDate(LocalDate date){
            List<Employe> emplEmboucherA = new ArrayList<>();
            for (Employe e : employes){
                if(e.getDateEmbauche().isBefore(date))
                    emplEmboucherA.add(e);
            }
            return emplEmboucherA;
        }

    public  int nombreEmployeEmbaucherAD (LocalDate date){
        int i=0;
        for (Employe e : employes){
            if(e.getDateEmbauche().isBefore(date))
                i++;
        }
        return i;
    }
    public List<Employe> embaucherGagnant(LocalDate date, double salaire){
        List<Employe> list= new ArrayList<>();
        for (Employe e : employes){
            if(e.getDateEmbauche().isBefore(date) && e.getSalaire()>salaire)
                list.add(e);
        }
        return list;
    }

    public Employe mieuxPayer() {
        Employe e1= employes.get(0);
        for (Employe e : employes) {
            if (e.getSalaire()>e1.getSalaire())
                e1= e;
        }
        return e1;

    }
    public static void main(String[] args) {
        // Création de l’objet GestionEmploye
        GestionEmploye gestion = new GestionEmploye();

        // Enregistrement de quelques employés
        gestion.enregistrer(new Employe("E001", "Diallo", 450000, LocalDate.of(2020, 5, 10)));
        gestion.enregistrer(new Employe("E002", "Ba", 350000, LocalDate.of(2021, 2, 15)));
        gestion.enregistrer(new Employe("E003", "Sow", 500000, LocalDate.of(2019, 10, 1)));
        gestion.enregistrer(new Employe("E004", "Sy", 300000, LocalDate.of(2022, 7, 20)));

        // Afficher tous les employés
        System.out.println("=== Liste des employés enregistrés ===");
        for (Employe e : gestion.employes) {
            System.out.println(e);
        }

        // Employés embauchés avant une certaine date
        LocalDate dateRef = LocalDate.of(2021, 1, 1);
        System.out.println("\nEmployés embauchés avant le " + dateRef + " :");
        List<Employe> avantDate = gestion.embaucherAvantDate(dateRef);
        for (Employe e : avantDate) {
            System.out.println(e);
        }

        // Nombre d’employés embauchés avant une date
        int nb = gestion.nombreEmployeEmbaucherAD(dateRef);
        System.out.println("\nNombre d’employés embauchés avant le " + dateRef + " : " + nb);

        // Employés embauchés avant une date et gagnant plus qu’un certain salaire
        System.out.println("\nEmployés embauchés avant le " + dateRef + " et gagnant plus de 400000 :");
        List<Employe> gagnants = gestion.embaucherGagnant(dateRef, 400000);
        for (Employe e : gagnants) {
            System.out.println(e);
        }

        // Employé le mieux payé
        System.out.println("\nEmployé le mieux payé :");
        System.out.println(gestion.mieuxPayer());
    }
}