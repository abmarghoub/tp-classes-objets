package com.ex1.tp;

public class Main {
	
	public static void main(String[] args) {
        Etudiant e1 = new Etudiant("Dupont", "Alice",5);
        Etudiant e2 = new Etudiant("Martin", "Bob", 6);
        e1.ajouterNote(14.5);
        e1.ajouterNote(12.0);
        e1.ajouterNote(16.0);
        e2.ajouterNote(10.0);
        e2.ajouterNote(13.5);
        
        
        e1.afficherNotes();
        System.out.println(e1);

        e2.afficherNotes();
        System.out.println(e2);
        
        
        
        
        
    }

}



