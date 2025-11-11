package org.fiche1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UnAnnuaire implements Annuaire{
    private Map<EmployeTP1, ArrayList<Integer>> map;

    public UnAnnuaire() {
        map= new HashMap<>();
    }

    @Override
    public boolean ajouter(EmployeTP1 e, ArrayList<Integer> numeros) {
        if(map.containsKey(e))
            return false;
        map.put(e,numeros);
        return true;
    }

    @Override
    public void ajouterNumero(EmployeTP1 e, int numero) {
        if (map.containsKey(e))
            map.get(e).add(numero);
    }

    @Override
    public void supprimer(EmployeTP1 e) {
        if (map.containsKey(e))
            map.remove(e);
    }

    @Override
    public void supprimer(EmployeTP1 e, int numero) {
        if (map.containsKey(e))
            map.remove(numero);

    }

    @Override
    public ArrayList<Integer> getNumeros(EmployeTP1 e) {
            return map.get(e);
    }

    @Override
    public void afficher() {
        for (EmployeTP1 e : map.keySet()){
            ArrayList<Integer> num = getNumeros(e);
                    System.out.println(e + "Numeros"+map);
        }
    }
    @Override
    public String toString() {
        String s = "";
        for (EmployeTP1 e : map.keySet()){
            ArrayList<Integer> num = getNumeros(e);
            s= s+e+"Numero : " +num+"\n";
        }
        return s;
    }

}
