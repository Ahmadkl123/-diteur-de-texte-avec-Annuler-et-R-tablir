public class SupprimerTexte implements CommandeTexte {
    private Document document;
    private int nombre;
    private String texteSupprime = "";

    public SupprimerTexte(Document document, int nombre) {
        this.document = document;
        this.nombre = nombre;
    }

    @Override
    public void executer() {
        // On mémorise le texte exact qui a été supprimé
        texteSupprime = document.supprimerFin(nombre);
    }

    @Override
    public void annuler() {
        document.ajouterTexte(texteSupprime);
    }
}