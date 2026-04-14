import java.util.*;

class Produit {
    int id;
    String nom;
    String description;
    double prix;
    int quantite;

    static int compteurProduits = 0;
    static int[] ids = new int[10];
    static String[] noms = new String[10];
    static String[] descriptions = new String[10];
    static double[] prixList = new double[10];
    static int[] quantites = new int[10];

    Produit(int id, String nom, String description, double prix, int quantite) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.quantite = quantite;
    }

    void ajouterProd(Produit p1) {
        if (compteurProduits < 10) {
            p1.id = compteurProduits + 1;
            ids[compteurProduits] = p1.id;
            noms[compteurProduits] = p1.nom;
            descriptions[compteurProduits] = p1.description;
            prixList[compteurProduits] = p1.prix;
            quantites[compteurProduits] = p1.quantite;

            compteurProduits++;
            System.out.println("Produit ajouté !");
        } else {
            System.out.println("Overflow !!");
        }
    }

    void modifierProduit(int id, String nom, String description, double prix, int quantite) {
        boolean found = false;

        for (int i = 0; i < compteurProduits; i++) {
            if (id == ids[i]) {
                noms[i] = nom;
                descriptions[i] = description;
                quantites[i] = quantite;
                prixList[i] = prix;
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Produit non trouvé !");
        }
    }

    void supprimerProd(int id) {
        boolean found = false;

        for (int i = 0; i < compteurProduits; i++) {
            if (id == ids[i]) {
                // shift all elements to the left
                for (int j = i; j < compteurProduits - 1; j++) {
                    ids[j] = ids[j + 1];
                    noms[j] = noms[j + 1];
                    descriptions[j] = descriptions[j + 1];
                    prixList[j] = prixList[j + 1];
                    quantites[j] = quantites[j + 1];
                }

                compteurProduits--;
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Produit non trouvé !");
        }
    }

    void getProduitById(int id) {
        boolean found = false;

        for (int i = 0; i < compteurProduits; i++) {
            if (id == ids[i]) {
                System.out.println("id: " + ids[i]);
                System.out.println("Nom: " + noms[i]);
                System.out.println("Description: " + descriptions[i]);
                System.out.println("Prix: " + prixList[i]);
                System.out.println("Quantité: " + quantites[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Produit non trouvé !");
        }
    }

    void getAllProducts() {
        if (compteurProduits == 0) {
            System.out.println("Nothing to get!!!");
        } else {
            for (int i = 0; i < compteurProduits; i++) {
                System.out.println("id: " + ids[i]);
                System.out.println("Nom: " + noms[i]);
                System.out.println("Description: " + descriptions[i]);
                System.out.println("Prix: " + prixList[i]);
                System.out.println("Quantité: " + quantites[i]);
                System.out.println("");
            }
        }
    }
}

public class Exercice_7 {
    public static void main(String[] args) {
        Produit manager = new Produit(0, "", "", 0, 0);

        Produit p1 = new Produit(0, "tele", "iphone", 2000, 23);
        Produit p2 = new Produit(0, "pc", "mac", 100000, 44);

        manager.ajouterProd(p1);
        manager.ajouterProd(p2);

        manager.modifierProduit(2, "telephone", "samsung", 1500, 33);

        manager.getAllProducts();

        manager.getProduitById(1);

        manager.supprimerProd(1);
        manager.getAllProducts();
    }
}