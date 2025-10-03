package com.ex3.tp;

import java.util.HashSet;
import java.util.Set;

public class Genre {
    private String nom;
    private Set<Livre> livres = new HashSet<>();

    public Genre(String nom) {
        this.nom = nom;
    }

    public String getNom() { return nom; }
    public Set<Livre> getLivres() { return livres; }

    public void ajouterLivre(Livre livre) {
        livres.add(livre);
    }

    public void supprimerLivre(Livre livre) {
        livres.remove(livre);
    }

    @Override
    public String toString() {
        return "Genre[nom=" + nom + ", nbLivres=" + livres.size() + "]";
    }
}
