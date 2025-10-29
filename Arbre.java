public class Arbre  extends Plante{
    private String type_Feuillage;
    private final double AbsorMoyenne=22;
    public Arbre(String n,int h,int a,double p,String type){
        super(n,h,a,p);
        type_Feuillage=type;
    }
    public void description(){
        System.out.println(super.toString()+" Type de feuillage: "+type_Feuillage+"\n");
    }
    public double absorptionCO2(){
        if(hauteur<=50){
            return AbsorMoyenne;
        }
        else{
            return AbsorMoyenne+3;
        }
    }
    public String getTypeFeuillage(){
        return type_Feuillage;
    }
}