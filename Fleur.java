public class Fleur extends Plante{
    private String couleur;
    private int moisF;
    public Fleur(String n,int h,int a,double p,String c,int m){
        super(n,h,a,p);
        couleur=c;
        moisF=m;
    }
    public void description(){
        System.out.println(super.toString()+" couleur:"+couleur);
    }
    public void fleurir(){
        if (moisF==4 ||moisF==5||moisF==6){
            System.out.println("Fleur est en fleurs\n");
        }
        else
            System.out.println("Fleur n'est pas en fleurs\n");
    }
    public String getNom(){
        return nom;
    }
    public void setNom(String n){
        nom=n;
    }
    public String getCouleur(){
        return couleur;
    }
}