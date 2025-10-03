package com.ex3.tp;

import java.util.ArrayList;
import java.util.List;

public class Auteur {
    private static int compteur = 0;      // compteur global
    private final int id;                 // identifiant unique
    private String nom;
    private List<Livre> livres = new ArrayList<>();

    public Auteur(String nom) {
        this.id = ++compteur;             // auto-incrémentation
        this.nom = nom;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public List<Livre> getLivres() { return livres; }

    public void ajouterLivre(Livre livre) {
        if (!livres.contains(livre)) {
            livres.add(livre);
        }
    }

    public void supprimerLivre(Livre livre) {
        if (livres.remove(livre)) {   // supprime le livre de la liste
            if (livre.getAuteur() == this) {
                livre.setAuteur(null); // mettre à jour la référence dans le livre
            }
        } else {
            System.out.println("Livre non trouvé pour cet auteur !");
        }
    }
    
    @Override
    public String toString() {
        return "Auteur[id=" + id +
               ", nom=" + nom +
               ", nbLivres=" + livres.size() +
               "]";
    }
}


