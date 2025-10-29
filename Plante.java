public class Plante{
    protected String nom;
    protected int hauteur;
    protected int age;
    protected double prix;
    public Plante(String n,int h,int a,double p){
        nom=n;
        hauteur=h;
        age=a;
        prix=p;
    }
    public String toString() {
        return "Nom: "+nom+" Hauteur: "+hauteur+" Age:"+age+" Prix: "+prix;        
    }
    public void description(){
        System.out.println(toString()+"\n");
    }
}