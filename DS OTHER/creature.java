public class creature extends carte{
    private String nom;
    private int nbPoint;
    private int nbPointDeVie;
    public creature(int cout, String nom, int nbPoint, int nbPointDeVie){
        super(cout);
        this.nom=nom;
        this.nbPoint=nbPoint;
        this.nbPointDeVie=nbPointDeVie;
        System.out.println("Une nouvelle créature.");
    }
    public String getNom() {
        return nom;
    }

    public int getPointsDegats() {
        return nbPoint;
    }

    public int getPointsVie() {
        return nbPointDeVie;
    }
    public String toString() {
        return nom + " " + nbPoint + "/" + nbPointDeVie;
    }

}
