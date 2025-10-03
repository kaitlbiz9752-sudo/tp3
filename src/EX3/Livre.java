package EX3;

import java.util.Objects;

public class Livre {

	 private static int compteur = 0;
	    private final int id;
	    private String titre;
	    private Auteur auteur;

	    public Livre(String titre, Auteur auteur) {
	        this.id = ++compteur;
	        this.titre = titre;
	        setAuteur(auteur); 
	    }

	    public int getId() { return id; }
	    public String getTitre() { return titre; }
	    public void setTitre(String titre) { this.titre = titre; }

	    public Auteur getAuteur() { return auteur; }

	    /**
	     * Affecte un nouvel auteur à ce livre en gérant la mise à jour bidirectionnelle.
	     * Si l'auteur change, on retire ce livre de l'ancien auteur, puis on l'ajoute au nouvel auteur.
	     */
	    public void setAuteur(Auteur nouveauA) {
	        if (this.auteur == nouveauA) return;

	        
	        if (this.auteur != null) {
	            this.auteur.supprimerLivreInterne(this);
	        }

	     
	        this.auteur = nouveauA;

	        
	        if (nouveauA != null) {
	            nouveauA.ajouterLivreInterne(this);
	        }
	    }

	    @Override
	    public String toString() {
	        String nomAuteur = (auteur != null) ? auteur.getNom() : "Inconnu";
	        return "Livre[id=" + id +
	               ", titre=" + titre +
	               ", auteur=" + nomAuteur +
	               "]";
	    }

	    @Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (!(o instanceof Livre)) return false;
	        Livre livre = (Livre) o;
	        return id == livre.id;
	    }

	    @Override
	    public int hashCode() {
	        return Objects.hash(id);
	    }
}
