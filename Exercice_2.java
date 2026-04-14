import java.util.*;
class Rectangle{
    double largeur;
    double hauteur;
    Rectangle(double largeur,double hauteur){
        this.largeur=largeur;
        this.hauteur=hauteur;
    }
    public double surface(){
        return largeur*hauteur;
    }
    public double perimetre(){
        return 2* (largeur+hauteur);
    }
}
public class Exercice_2 {
    public static void main(){
        Rectangle r=new Rectangle(12,76);
        Scanner s=new Scanner(System.in);
        System.out.println("la surface de la rectangle est "+r.surface());
        System.out.println("la surface de la rectangle est "+r.perimetre());
    }

}
