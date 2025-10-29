public class carte{
    protected double cout;
    public carte(int cout) {
        this.cout = cout;
    }
    public double getCout() {
        return cout;
    }
    public String toString() {
        return "Carte de coût " + cout;
    }
}