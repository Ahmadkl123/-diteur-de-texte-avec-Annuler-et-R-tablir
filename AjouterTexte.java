public class AjouterTexte implements CommandeTexte {
    private Document document;
    private String texte;

    public AjouterTexte(Document document, String texte) {
        this.document = document;
        this.texte = texte;
    }

    @Override
    public void executer() {
        document.ajouterTexte(texte);
    }

    @Override
    public void annuler() {
        document.supprimerFin(texte.length());
    }
}