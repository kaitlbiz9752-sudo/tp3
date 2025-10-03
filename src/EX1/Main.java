package EX1;

public class Main {
	public static void main(String[] args) {
      
        Etudiant e1 = new Etudiant("Dupont", "Alice");
        Etudiant e2 = new Etudiant("Martin", "Bob");

        
        e1.ajouterNote(14.5);
        e1.ajouterNote(12.0);
        e1.ajouterNote(16.0);
        e1.ajouterNote(18.0);  
        e1.ajouterNote(11.5);
        e1.ajouterNote(15.0);  

        e2.ajouterNote(10.0);
        e2.ajouterNote(13.5);
        e2.ajouterNote(14.0);

       
        e1.afficherNotes();
        System.out.println(e1);

        e2.afficherNotes();
        System.out.println(e2);

      
        System.out.println("\nSuppression de la dernière note de Alice...");
        e1.supprimerDerniereNote();
        e1.afficherNotes();
        System.out.println(e1);

        System.out.println("\nSuppression de la dernière note de Bob...");
        e2.supprimerDerniereNote();
        e2.afficherNotes();
        System.out.println(e2);
    }

}
