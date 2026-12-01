package techstore;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Client extends Personne {
	private ArrayList<Element> panier;
	private static int idFacture=0;
	public Client(String cin, String nom, String prenom, Adresse adresse, ArrayList<Element> panier ) {
		super(cin, nom, prenom, adresse);
		this.panier=panier;
	}
	public Client(String cin, String nom, String prenom, Adresse adresse ) {
		super(cin, nom, prenom, adresse);
		this.panier=new ArrayList<Element>();
	}
	public ArrayList<Element> getPanier() {
		return panier;
	}
	public void setPanier(ArrayList<Element> panier) {
		this.panier = panier;
	}
	 public Element trouverArticle(String reference) {

	        for (Element e : panier) {

	            if (e.getArticle().getReference().equals(reference)) {
	                return e;
	            }
	        }
			return null;

	    }
	 public void ajouterAuPanier( Stock stock,String reference,int quantite) {
         
	        Element e = stock.trouverArticle(reference);
	        if (e == null) {
	            System.out.println("Article introuvable .");
	            
	        }

	        if (quantite <= 0) {
	            System.out.println("Quantité invalide.");
	            
	        }

	        Element existe = trouverArticle(reference);
	        if (existe != null) {
	            existe.setQuantite(
	                existe.getquantite() + quantite );
	        } else {
	            panier.add(new Element(e.getArticle(), quantite));
	            
	        }
	    }
	 public void mettreAjourQuantite(String reference,int nouvelleQ) {
	        Element e = trouverArticle(reference);
	        if (e != null) {
	            if (nouvelleQ > 0) {
	                e.setQuantite(nouvelleQ);
	            } else {
	                System.out.println("Quantité invalide.");
	            }

	        } else {
	            System.out.println("Article n'existe pas sans le panier.");
	        }
	    }
	
	 public void supprimerArticle(String reference) {

	        Element e = trouverArticle(reference);

	        if (e != null) {
	            panier.remove(e);
	        } else {
	            System.out.println("Article introuvable.");
	        }
	    }
	 public void annulerCommande() {
	        panier.clear();
	    }
	 @Override
	 public String toString() {
		 String des=super.toString();
		 des+="mon panier";
		 for (Element e:panier) {
			 des+=e.toString() + "\n";}
		     return des;
	}
	 public void afficherMonPanier() {
	        System.out.println(this.toString());
	    }

	    public void afficherStockCroissant(Stock stock) {
	        stock.afficherCroissant();
	    }

	    public void afficherStockDecroissant(Stock stock) {
	        stock.afficherDecroissant();
	    }

      public double genererFacture() {

        double total = 0;

        String facture = "Article\tQuantite\tPrix unitaire\n";

        String path = "/home/marwa/eclipse-workspace/TechStore/factures/";

        String file = path + "Facture_" + idFacture + ".txt";

        for (Element e : getPanier()) {

            total += e.getPrixArticle() * e.getquantite();

            facture += e.getReferenceArticle()
                    + "\t\t\t" + e.getquantite()
                    + "\t\t\t" + e.getPrixArticle()
                    + "\n";
        }

        facture += "\n--------------------------------\n"
                + "\t\tTotal :\t" + total;

        try {

            BufferedWriter br = new BufferedWriter(
                    new FileWriter(file)
            );

            br.write(facture + "\n\n");

            br.close();

        } catch (IOException e) {

            e.printStackTrace();
        }

        idFacture++;

        return total;
    }


	    public void finaliserCommande(Stock stock) {

	        if (panier.isEmpty()) {
	            System.out.println("panier vide");
	            return;
	        }

	        double total =genererFacture() ;

	        for (Element e : panier) {
	            total += e.getArticle().getPrix() * e.getquantite();
	        }

	        System.out.println("Total est : " + total);
	        for (Element e : getPanier()) {

	            for (Element s : stock.getArticleList()) {

	                if (s.getReferenceArticle()
	                        .equals(e.getReferenceArticle())) {

	                    s.setQuantite(
	                        s.getquantite() - e.getquantite()
	                    );

	                    break;
	                }
	            }
	        }
	        annulerCommande();
	        System.out.println("Commande finalisée");
	       
	 }
}
