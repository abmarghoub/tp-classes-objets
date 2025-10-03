package com.ex3.tp;

import java.util.HashSet;
import java.util.Set;

public class Bibliotheque {
    private static int compteur = 0;
    private final int id;
    private String nom;
    private Set<Livre> collection = new HashSet<>();

    public Bibliotheque(String nom) {
        this.id = ++compteur;
        this.nom = nom;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public Set<Livre> getCollection() { return collection; }

    public void ajouterLivre(Livre livre) {
        collection.add(livre);
    }
    
    public void supprimerLivre(Livre livre) {
        if (!collection.remove(livre)) {
            System.out.println("Livre non trouvé dans la bibliothèque !");
        }
    }

    @Override
    public String toString() {
        return "Bibliotheque[id=" + id +
               ", nom=" + nom +
               ", taille=" + collection.size() +
               "]";
    }
}


