package techstore;
import java.util.Scanner;
public class TestTest {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Stock stock = new Stock();

        Administrateur gerant = new Administrateur(
            "12345678", "Ben Ali", "Ahmed",
            new Adresse("monastir", 1350), stock
        );

        Client client = new Client(
            "98765432", "Trabelsi", "Marwa",
            new Adresse("sousse", 4000)
        );

        int choix;

        
        do {

            System.out.println("Choisir");
            System.out.println("1 - Administrateur");
            System.out.println("2 - Client");
    
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();

            if (choix == 1) {

                int c;

                do {
                    System.out.println("menu gerant");
                    System.out.println("0 - Ajouter un article");
                    System.out.println("1 - Modifier un article");
                    System.out.println("2 - Supprimer un article");
                    System.out.println("3 - Afficher le stock");
                    System.out.println("4 - Quitter");

                    System.out.print("Votre choix : ");
                    c = scanner.nextInt();

                    switch (c) {

                        case 0:
                            System.out.print("ID de l'article : ");
                            int id = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Nom de l'article : ");
                            String nom = scanner.nextLine();

                            System.out.print("Prix de l'article : ");
                            double prix = scanner.nextDouble();

                            System.out.print("Quantité : ");
                            int quantite = scanner.nextInt();

                            Article article = new Article(id, nom, prix);

                            gerant.ajouterArticle(article, quantite);

                            System.out.println("Article ajouté");
                            System.out.println("Référence : "+ article.getReference());
                                    
                            break;

                        case 1:
                            System.out.print("Référence de l'article : ");
                            String refModif = scanner.next();
                            scanner.nextLine();

                            System.out.print("Nouveau nom : ");
                            String nNom = scanner.nextLine();

                            System.out.print("Nouveau prix : ");
                            double nPrix = scanner.nextDouble();

                            System.out.print("Nouvelle quantité : ");
                            long nQte = scanner.nextLong();

                            gerant.modifierArticle(
                                refModif, nNom, nPrix, nQte
                            );
                            break;

                        case 2:
                            System.out.print("Référence à supprimer : ");
                            String refSup = scanner.next();

                            gerant.supprimerArticle(refSup);
                            break;

                        case 3:
                            gerant.afficherStock();
                            break;

                        case 4:
                            System.out.println(
                                "Retour au menu principal..."
                            );
                            break;

                        default:
                            System.out.println("Choix invalide !");
                    }

                } while (c != 4);
            }

            else if (choix == 2) {

                System.out.println("Bonjour cher/chère client(e)");

                int ch;

                do {
                    System.out.println("menu client");
                    System.out.println("0 : Ajouter un article au panier");
                    System.out.println("1 : Consulter mon panier");
                    System.out.println("2 : Consulter les articles en stock");
                    System.out.println("3 : Mettre à jour la quantité d'un article dans le panier");
                    System.out.println("4 : Supprimer un article du panier");
                    System.out.println("5 : Finaliser la commande");
                    System.out.println("6 : Annuler la commande");
                    System.out.println("7 : Quitter");

                    System.out.print("Votre choix : ");
                    ch = scanner.nextInt();

                    switch (ch) {

                        case 0:
                            System.out.print("Référence de l'article : ");
                            String reference = scanner.next();

                            System.out.print("Quantité souhaitée : ");
                            int qte = scanner.nextInt();

                            client.ajouterAuPanier(
                                stock, reference, qte
                            );
                            break;

                        case 1:
                            client.afficherMonPanier();
                            break;

                        case 2:
                            System.out.println("1 - Prix croissant");
                            System.out.println("2 - Prix décroissant");

                            System.out.print("Votre choix : ");
                            int ordre = scanner.nextInt();

                            if (ordre == 1) {
                                client.afficherStockCroissant(stock);
                            }
                            else if (ordre == 2) {
                                client.afficherStockDecroissant(stock);
                            }
                            else {
                                System.out.println("Choix invalide !");
                            }
                            break;

                        case 3:
                            System.out.print("Référence de l'article : ");
                            String refMaj = scanner.next();

                            System.out.print("Nouvelle quantité : ");
                            int nouvelleQ = scanner.nextInt();

                            client.mettreAjourQuantite(
                                refMaj, nouvelleQ
                            );
                            break;

                        case 4:
                            System.out.print("Référence à supprimer : ");
                            String refSupp = scanner.next();

                            client.supprimerArticle(refSupp);
                            break;

                        case 5:
                            client.finaliserCommande(stock);
                            break;

                        case 6:
                            client.annulerCommande();
                            System.out.println("Votre panier est vide");
                            break;

                        case 7:
                            System.out.println( "Quitter");
                           
                            break;

                        default:
                            System.out.println("Choix invalide ");
                    }

                } while (ch != 7);
            }

            else if (choix == 0) {
                System.out.println("Quitter");
            }

            else {
                System.out.println("Choix invalide ");
            }

        } while (choix != 0);

        scanner.close();
    }
}
             


	        
	        

	       
                	

	            


	        

