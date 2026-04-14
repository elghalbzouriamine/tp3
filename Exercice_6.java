import java.util.*;
class Voiture{
    String marque;
    private double vitess;
    private static final int VITESSE_MAX = 240;
    Voiture(String marque){
        this.vitess=0;
        this.marque=marque;
    }
    void accelerer(double a){
        this.vitess+=a;
        if(this.vitess>VITESSE_MAX) {
            this.vitess = VITESSE_MAX;
            System.out.println("reached speed limit!");
        }
        System.out.println("vitess actual : "+this.vitess);
    }
    void freiner(double a){
        this.vitess-=a;
        if(vitess<=0)
            this.vitess=0;
        System.out.println("vitess actuelle: "+this.vitess);


    }


}
public class Exercice_6 {
    public static void main(String[] args){
        Voiture v1=new Voiture("mercedes");
        Voiture v2=new Voiture("Volkswagen");
        v1.accelerer(440);
        v2.accelerer(140);
        v1.freiner(230);
        v2.freiner(160);

    }
}
