package com.ex3.tp;
import java.util.HashSet;
import java.util.Set; 
public class Livre {
    private static int compteur = 0;
    private final int id;
    private String titre;
    private Auteur auteur;

    public Livre(String titre, Auteur auteur) {
        this.id = ++compteur;
        this.titre = titre;
        this.auteur = auteur;
        auteur.ajouterLivre(this);       
    }

    public int getId() { return id; }
    public String getTitre() { return titre; }
    public Auteur getAuteur() { return auteur; }
    
    public void setAuteur(Auteur auteur) {
        this.auteur = auteur;
    }
    
    private Set<Genre> genres = new HashSet<>();

    public void ajouterGenre(Genre g) {
        genres.add(g);
        g.ajouterLivre(this);
    }

    public void supprimerGenre(Genre g) {
        genres.remove(g);
        g.supprimerLivre(this);
    }

    public Set<Genre> getGenres() {
        return genres;
    }

    @Override
    public String toString() {
    	String nomAuteur = (auteur != null) ? auteur.getNom() : "Aucun";
        return "Livre[id=" + id +
               ", titre=" + titre +
               ", auteur="  + nomAuteur +
               "]";
    }
}