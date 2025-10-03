package com.ex1.tp;
import java.util.Arrays;
import java.io.*;

public class Etudiant {
	private static int compteur = 0;
	private final int id;
	private String nom;
	private String prenom;
	private double[] notes;
	private int nbNotes;
	private final int maxNotes;
	
	
	public Etudiant(String nom, String prenom, int maxNotes) {
	    this.id = ++compteur;
	    this.nom = nom;
	    this.prenom = prenom;
	    this.notes = new double[Math.min(5, maxNotes)];
	    this.nbNotes = 0;
	    this.maxNotes = maxNotes;
	}
	
	public void ajouterNote(double note) {
		
		if (nbNotes >= maxNotes) {
	        System.out.println("Nombre maximal de notes atteint ");
	        return;
	    }
		
	    if (nbNotes == notes.length) {
	        double[] tmp = new double[Math.min(notes.length * 2, maxNotes)];
	        System.arraycopy(notes, 0, tmp, 0, notes.length);
	        notes = tmp;
	    }
	    notes[nbNotes++] = note;
	}
	
	public double calculerMoyenne() {
	    if (nbNotes == 0) return 0.0;
	    double somme = 0;
	    for (int i = 0; i < nbNotes; i++) {
	        somme += notes[i];
	    }
	    return somme / nbNotes;
	}
	
	public void afficherNotes() {
	    System.out.print("Notes de " + nom + " " + prenom + " : ");
	    for (int i = 0; i < nbNotes; i++) {
	        System.out.print(notes[i]);
	        if (i < nbNotes - 1) System.out.print(", ");
	    }
	    System.out.println();
	}
	
	public void supprimerDerniereNote() {
        if (nbNotes > 0) {
            nbNotes--;
        } else {
            System.out.println("Aucune note à supprimer !");
        }
    }
	
	public void trierNotes() {
	    Arrays.sort(notes, 0, nbNotes);
	}
	
	public void ecrireDansFichier(String nomFichier) {
	    try (PrintWriter pw = new PrintWriter(new FileWriter(nomFichier, true))) {
	        pw.println(this.id + ";" + this.nom + ";" + this.prenom + ";" + this.nbNotes);
	        for (int i = 0; i < nbNotes; i++) {
	            pw.print(notes[i]);
	            if (i < nbNotes - 1) pw.print(",");
	        }
	        pw.println();
	    } catch (IOException e) {
	        System.out.println("Erreur d'écriture : " + e.getMessage());
	    }
	}
	
	public static void lireDepuisFichier(String nomFichier) {
	    try (BufferedReader br = new BufferedReader(new FileReader(nomFichier))) {
	        String ligne;
	        while ((ligne = br.readLine()) != null) {
	            System.out.println(ligne);
	        }
	    } catch (IOException e) {
	        System.out.println("Erreur de lecture : " + e.getMessage());
	    }
	}
	
	@Override
	public String toString() {
	    return "Etudiant[id=" + id +
	           ", nom=" + nom +
	           ", prenom=" + prenom +
	           ", moyenne=" + String.format("%.2f", calculerMoyenne()) +
	           "]";
	}
	
	
}

