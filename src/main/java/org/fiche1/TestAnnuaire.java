package org.fiche1;

import java.util.ArrayList;
import java.util.List;

public class TestAnnuaire {
  public static void main(String[] args) {

             Annuaire an = new UnAnnuaire();

             // création de listes de numéros de téléphone
             ArrayList<Integer> lst1, lst2, lst3, lst4;
             lst1 = new ArrayList<Integer>();
             lst1.add(7701);
             lst2 = new ArrayList<Integer>();
             lst2.add(7702);lst2.add(3301);
             lst3 = new ArrayList<Integer>();
             lst3.add(7703);
             lst4 = new ArrayList<Integer>();
             lst4.add(7704);
             // ajout de quatre employés à l’annuaire
             EmployeTP1 e1 = new EmployeTP1(Civilite.MLLE,"DIOUF","Nafissatou","Caissière");
             an.ajouter(e1, lst1);
             an.ajouter(new EmployeTP1(Civilite.MR,"FALL","Aliou","Chauffeur"), lst2);
             an.ajouter(new EmployeTP1(Civilite.MME,"DIATTA","Jeanne","Receveur"), lst3);
             an.ajouter(new EmployeTP1(Civilite.MR,"NDIAYE","Lamine","Chauffeur"), lst4);

             System.out.println("------------------------------");
             System.out.println(an);
             System.out.println("---  Recherche des numéros de Mlle Nafissation DIOUF\n---------------------------");

             // Recherche des numéros de Mlle Nafissation DIOUF
             System.out.println("Numeros de " + e1);
             System.out.println(an.getNumeros(e1));

             // Recherche des numéros M. Aliou FALL
             EmployeTP1 e2 = new EmployeTP1(Civilite.MR,"FALL","Aliou","Chauffeur");
             System.out.println("Numeros de " + e2);
             System.out.println(an.getNumeros(e2));
  }

  }

