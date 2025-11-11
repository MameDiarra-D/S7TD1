package org.fiche1;

import java.util.HashMap;
import java.util.Map;

public class Parking {
    private int capacite;
    private Map<Integer, Voiture> voitureMap = new HashMap<Integer,Voiture>();

    public Parking(int capacite, Map<Integer, Voiture> voitureMap) {
        this.capacite = capacite;
        this.voitureMap = voitureMap;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public Map<Integer, Voiture> getVoitureMap() {
        return voitureMap;
    }

    public void setVoitureMap(Map<Integer, Voiture> voitureMap) {
        this.voitureMap = voitureMap;
    }
    public void garer(Voiture v, int place) throws  PlaceInexistanteException,PlaceOccupeeException{
        if(place<1 || place > capacite) {
            throw new PlaceInexistanteException("cet  numero n'existe pas ");
        }
        if (voitureMap.containsKey(place)) {
            throw new PlaceOccupeeException("cette place est occupee");
        }
        voitureMap.put(place, v);
    }

    public void retirer(int place) throws PlaceInexistanteException,PlaceNonOccupeeException{
        if(place<1 || place > capacite) {
            throw new PlaceInexistanteException("cet  numero n'existe pas ");
        }
        if (!voitureMap.containsKey(place)){
            throw new PlaceNonOccupeeException("cette place est libre");
        }
        voitureMap.remove(place);
    }
//    public void afficher (){
//        for (Voiture v : voitureMap.values()){
//            System.out.println(v);
//        }
//    }
public void afficher() {
    if (voitureMap.isEmpty()) {
        System.out.println("Aucune voiture garée pour le moment.");
    } else {
        for (Map.Entry<Integer, Voiture> entry : voitureMap.entrySet()) {
            int place = entry.getKey();
            Voiture v = entry.getValue();
            System.out.println("Place " + place + " → marque: " + v.getMarque() + " - Matricule: " + v.getNumero() + " -  couleur :" + v.getCouleur());
        }
    }
}


    public int placeOccupee(String numeroI) {
        for (Integer i : voitureMap.keySet()) {
            Voiture v = voitureMap.get(i);
            if (v != null && v.getNumero().equals(numeroI)) {
                return i;
            }
        }
        return -1;
    }




}
