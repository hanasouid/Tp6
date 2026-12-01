package techstore;
public class Administrateur extends Personne {
	private Stock stock;
    public Administrateur(String cin, String nom, String prenom, Adresse adresse) {
		super(cin, nom, prenom, adresse);
		this.stock=new Stock();
		
	}
    public Administrateur(String cin, String nom, String prenom, Adresse adresse, Stock stock) {
		super(cin, nom, prenom, adresse);
		this.stock=stock;
		
	}
	public Stock getStock() {
		return stock;
	}
	public void setStock(Stock stock) {
		this.stock = stock;
	}
	public void ajouterArticle(Article article, int quantite) {
	        stock.ajouterArticle(article, quantite);
	 }
	public void modifierArticle(String reference,String nNom,double nPrix,
		     long nQuantite) {
		     stock.modifierArticle(reference, nNom, nPrix, nQuantite); {
	}
    }
	public void supprimerArticle(String reference) {
		stock. supprimerArticle( reference);
		
	}
	public void afficherStock() {
		System.out.println(stock);
	}
	
	 public String toString() {
	        return super.toString()+
	               "\nStock : \n" +
	                stock;
	    }
}
