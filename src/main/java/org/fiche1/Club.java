package org.fiche1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Club {

    private Map<String, Membre> membres= new HashMap<String, Membre>();

    public void ajouter(Membre membre) throws IdentifiantExistantException {
        if (membres.containsKey(membre.getIdentifiant())) {
            throw new IdentifiantExistantException(
                    "L’identifiant '" + membre.getIdentifiant() + "' est déjà utilisé par un autre membre."
            );
        }
        membres.put(membre.getIdentifiant(), membre);
        System.out.println("✅ Membre ajouté avec succès !");
    }

    // ----- Méthode modifier -----
    public void modifier(String identifiant) throws InexistantMembreException {
        if (!membres.containsKey(identifiant)) {
            throw new InexistantMembreException(
                    "Aucun membre trouvé avec l’identifiant '" + identifiant + "'."
            );
        }

        // Récupération du membre à modifier
        Membre m = membres.get(identifiant);

        Scanner sc = new Scanner(System.in);

        System.out.println("🔹 Modification du membre : " + m.getNom());
        System.out.print("Nouveau nom : ");
        String nom = sc.nextLine();
        System.out.print("Nouvelle profession : ");
        String profession = sc.nextLine();
        System.out.print("Nouveau sexe (Homme/Femme) : ");
        String sexe = sc.nextLine();
        System.out.print("Nouveau téléphone : ");
        String telephone = sc.nextLine();

        // Mise à jour des informations
        m.setNom(nom);
        m.setProfession(profession);
        m.setSexe(sexe);
        m.setTel(telephone);

        System.out.println("✅ Membre modifié avec succès !");
    }
    public void supprimer(String identifiant) throws InexistantMembreException{
        if (membres.containsKey(identifiant)){
            throw new InexistantMembreException("cet membre ne figure pas sur la liste");
        }
        membres.remove(identifiant);
    }

    public void afficher() {
        if (membres.isEmpty()) {
            System.out.println("Aucun membre enregistré.");
        } else {
            System.out.println("📋 Liste des membres du club :");
            for (Membre m : membres.values()) {
                System.out.println(m);
            }
        }
    }
}
