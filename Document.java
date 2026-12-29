public class Document {
    private String contenu = "";

    public void ajouterTexte(String texte) {
        this.contenu += texte;
    }

    public String supprimerFin(int nombre) {
        if (nombre <= 0 || contenu.isEmpty()) {
            return "";
        }
        int debut = Math.max(0, contenu.length() - nombre);
        String texteSupprime = contenu.substring(debut);
        contenu = contenu.substring(0, debut);
        return texteSupprime;
    }

    public void afficher() {
        System.out.println("Document : \"" + contenu + "\"");
    }
}