import jdk.jshell.Snippet;

import java.util.*;
class CompteBancaire{
    int numero;
    double sold;
    CompteBancaire(int numero,double sold){
        this.numero=numero;
        this.sold=sold;
    }
    void diposer(double amount){
        sold+=amount;
        System.out.println(" diposit done!");
    }
    void retirer(double amount){
        sold-=amount;
        System.out.println("withdraw done!");
    }
    void transfer(CompteBancaire c){
        Scanner s=new Scanner(System.in);
        System.out.println("enter the amount that you want to transfer: ");
        double t=s.nextDouble();
        this.sold-=t;
        c.sold+=t;
        System.out.println(" transfer done!");
    }
    void afficherSold(){
        System.out.println("votre sold: "+this.sold);
    }
}
public class Exercice_5 {
    public static void main(String[] args){
        CompteBancaire c1=new CompteBancaire(1,234567);
        CompteBancaire c2=new CompteBancaire(2,234567);
        c1.diposer(345);
        c1.retirer(3485);
        c1.transfer(c2);
        c1.afficherSold();

    }


}
