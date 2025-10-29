public class main {
    public static void main(String[] args) {
        System.out.println("    Pépinière GREEN HAMDS");
        Pepiniere pépinière = new Pepiniere();
        Fleur rose = new Fleur(null, 30, 12, 15.99, "Rouge", 2);
        Fleur tulige = new Fleur("Tulige", 20, 8, 12.99, "Jaune", 4);
        Arbre chêne = new Arbre("Chêne", 200, 60, 80.99, "Caduque");
        Arbre sapin = new Arbre("Sapin", 150, 30, 59.99, "Persistant");
        
        rose.setNom("Rose");
        
        System.out.println("la " + rose.getNom() + " a le couleur " + rose.getCouleur());
        

        pépinière.ajoutPlante(rose);
        pépinière.ajoutPlante(tulige);
        pépinière.ajoutPlante(chêne);
        pépinière.ajoutPlante(sapin);
        
        pépinière.afficherInventaire();
        System.out.println("Total Aborption C02    " + pépinière.totalAbsorptionTotaleCO2());
        System.out.println("Nombre d'arbres Caduques dans la pépinière : " + pépinière.compterArbresCaduques());
    }
}
