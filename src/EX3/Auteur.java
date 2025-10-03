package EX3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Auteur {

	 private static int compteur = 0;
	    private final int id;
	    private String nom;
	    private final List<Livre> livres = new ArrayList<>();

	    public Auteur(String nom) {
	        this.id = ++compteur;
	        this.nom = nom;
	    }

	    public int getId() { return id; }
	    public String getNom() { return nom; }
	    public void setNom(String nom) { this.nom = nom; }

	    /**
	     * Retourne une vue non modifiable de la liste pour éviter modifications externes.
	     */
	    public List<Livre> getLivres() {
	        return Collections.unmodifiableList(livres);
	    }

	    /**
	     * Ajoute le livre à la liste si non présent.
	     * Ne modifie pas l'auteur du livre (cette responsabilité est gérée par Livre.setAuteur).
	     */
	    void ajouterLivreInterne(Livre livre) {
	        if (livre != null && !livres.contains(livre)) {
	            livres.add(livre);
	        }
	    }

	    /**
	     * Supprime le livre de la liste (utilisé lors d'un changement d'auteur).
	     */
	    void supprimerLivreInterne(Livre livre) {
	        livres.remove(livre);
	    }

	    @Override
	    public String toString() {
	        return "Auteur[id=" + id +
	               ", nom=" + nom +
	               ", nbLivres=" + livres.size() +
	               "]";
	    }

	    @Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (!(o instanceof Auteur)) return false;
	        Auteur auteur = (Auteur) o;
	        return id == auteur.id;
	    }

	    @Override
	    public int hashCode() {
	        return Objects.hash(id);
	    }
}
