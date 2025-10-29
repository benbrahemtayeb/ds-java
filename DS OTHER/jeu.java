public class jeu {
    private carte[] TabCartes;
    private int nb=0;
    private int taille=10;
    public jeu(){
        System.out.println("on change de main");
        TabCartes=new carte[taille];
    }
    public void ajouter(carte c){
    if (nb<taille) {
        TabCartes[nb] = c;
        nb++;
    } 
    else 
        System.out.println("Le jeu est plein");
    }
    public void jouer(){
        System.out.println("Je joue une carte...");
        System.out.println("La carte jouée est :");
        for(int i=0;i<nb-1;i++){
            if(TabCartes[i] instanceof creature){
                System.out.println("Un creature "+TabCartes[i].toString());
            }
            else if(TabCartes[i] instanceof terrain){
                System.out.println("Un terrain "+TabCartes[i].toString());
                
            }
            else if(TabCartes[i] instanceof sortilege){
                System.out.println("un sortilege "+TabCartes[i].toString());
            }
            for (int j=i;j<nb-1;j++) {
                    TabCartes[j]=TabCartes[j + 1];
                }
            TabCartes[nb - 1] = null;
            nb--;
            break;
        }
    }
    public void affiche() {
        for (int i=0;i<nb;i++) {
            if (TabCartes[i] != null) {    
                if(TabCartes[i] instanceof terrain){
                    System.out.println("un terrain "+TabCartes[i].toString());
                    
                }
                else if(TabCartes[i] instanceof creature){
                    System.out.println("Un creature "+TabCartes[i].toString());
                }
                else if(TabCartes[i] instanceof sortilege){
                    System.out.println("un sortilege "+TabCartes[i].toString());
                }
                
            }
        }
    }

               

}


