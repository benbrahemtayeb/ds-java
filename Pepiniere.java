public class Pepiniere {
    private Plante[] inventaire;
    private final int MAX_PLANTES=1000;
    private int nombreDePlantes=0;
    public Pepiniere(){
        inventaire=new Plante[MAX_PLANTES];
    }
    public void ajoutPlante(Plante P){
        if(nombreDePlantes<MAX_PLANTES){
            inventaire[nombreDePlantes]=P;
            nombreDePlantes++;
        }
        else{
            System.out.println("La pépinière est pleine");
        }
    }
    public void afficherInventaire(){
        System.out.println("Inventaire de la pépinière\n");
        for(int i=0;i<nombreDePlantes;i++){
            System.out.println("Plante #"+(i+1));
            if(inventaire[i] instanceof Fleur){
                Fleur fleur = (Fleur) inventaire[i];
                fleur.description();
                fleur.fleurir();
            }
            else {
                inventaire[i].description();
            }
        }
    }
    public double totalAbsorptionTotaleCO2() {
        double total=0;
        for (int i=0;i<nombreDePlantes;i++) {
            if (inventaire[i] instanceof Arbre) {
                Arbre arbre= (Arbre) inventaire[i];
                total += arbre.absorptionCO2();
            }
        }
        return total;
    }
    public int compterArbresCaduques() {
        int count=0;
        for (int i=0;i<nombreDePlantes;i++) {
            if (inventaire[i] instanceof Arbre) {
                Arbre arbre= (Arbre) inventaire[i];
                if (arbre.getTypeFeuillage().compareToIgnoreCase("Caduque")==0){
                    count++;
                }
            }
        }
        return count;
    }

}
