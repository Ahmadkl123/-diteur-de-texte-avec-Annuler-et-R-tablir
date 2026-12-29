
import java.util.Stack;

public class Editeur {
    private Stack<CommandeTexte> historique = new Stack<>();
    private Stack<CommandeTexte> annulations = new Stack<>();

    public void executerCommande(CommandeTexte c) {
        c.executer();
        historique.push(c);
        // Une nouvelle action invalide la possibilité de rétablir d'anciennes actions
        annulations.clear();
    }

    public void undo() {
        if (historique.isEmpty()) {
            System.out.println("Aucune action à annuler.");
            return;
        }
        CommandeTexte derniere = historique.pop();
        derniere.annuler();
        annulations.push(derniere);
    }

    public void redo() {
        if (annulations.isEmpty()) {
            System.out.println("Aucune action à rétablir.");
            return;
        }
        CommandeTexte annulee = annulations.pop();
        annulee.executer();
        historique.push(annulee);
    }
}