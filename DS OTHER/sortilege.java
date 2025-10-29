public class sortilege extends carte{
    private String nom;
    private String explication;
    public sortilege(int cout, String nom, String explication) {
        super(cout);
        this.nom = nom;
        this.explication = explication;
        System.out.println("Un sortilège de plus.");
    }
    public String getNom() {
        return nom;
    }
    public String getExplication() {
        return explication;
    }
    public String toString() {
        return nom;
    }
}
