public class terrain extends carte{
    private char couleur;
    public terrain(char couleur) {
        super(0);
        this.couleur = couleur;
        System.out.println("Un nouveau terrain.");
    }
    public char getCouleur() {
        return couleur;
    }
    private String getCouleurComplet() {
        switch (couleur) {
            case 'B': return "Blanc";
            case 'b': return "Bleu";
            case 'n': return "Noir";
            case 'r': return "Rouge";
            case 'v': return "Vert";
            default: return "Inconnu";
        }
    }
    public String toString() {
        return getCouleurComplet();
    }
}
