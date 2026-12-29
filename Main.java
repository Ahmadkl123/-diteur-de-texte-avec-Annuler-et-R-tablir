public class Main {
    public static void main(String[] args) {
        // 1. Créer un document vide
        Document doc = new Document();
        Editeur editeur = new Editeur();

        // 8. Tester undo et redo sur des piles vides
        editeur.undo();
        editeur.redo();

        // 2. Ajouter "Bonjour "
        editeur.executerCommande(new AjouterTexte(doc, "Bonjour "));
        doc.afficher();

        // 3. Ajouter "tout le monde"
        editeur.executerCommande(new AjouterTexte(doc, "tout le monde"));
        doc.afficher();

        // 4. Undo (annule le deuxième ajout)
        System.out.println("--- Undo ---");
        editeur.undo();
        doc.afficher();

        // 5. Redo (rétablit le deuxième ajout)
        System.out.println("--- Redo ---");
        editeur.redo();
        doc.afficher();

        // 6. Supprimer les 5 derniers caractères ("monde") puis annuler
        System.out.println("--- Supprimer 5 caractères ---");
        editeur.executerCommande(new SupprimerTexte(doc, 5));
        doc.afficher();

        System.out.println("--- Undo de la suppression ---");
        editeur.undo();
        doc.afficher();

        // 7. Annuler puis exécuter une nouvelle commande -> redo impossible
        System.out.println("--- Nouvelle commande après undo ---");
        editeur.executerCommande(new AjouterTexte(doc, "UPF"));
        doc.afficher();
        editeur.redo(); // Doit afficher qu'aucune action ne peut être rétablie
    }
}