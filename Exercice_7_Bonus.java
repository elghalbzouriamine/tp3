import java.util.*;
class RandomGame{
    int randomNumber;
    int tentatives;
    boolean finish;
    RandomGame(){
        Random random=new Random();
        this.randomNumber=random.nextInt(11);
        this.tentatives=0;
        this.finish=false;

    }
    void play(){
        Scanner s=new Scanner(System.in);
        while (!finish) {
            System.out.println("entrer un nomber entre 1 et 10: ");
            int choix = s.nextInt();
            tentatives++;
            if (choix < randomNumber) {
                System.out.println("Plus grand !");
            } else if (choix > randomNumber)
                System.out.println("plus petit!!!");
            else {
                System.out.println("Bravoo!!!!");
                finish = true;
                Score();
            }

        }

    }
    void Score(){
        System.out.println("le nombre de tentatives: "+tentatives);
        switch (tentatives) {
            case 1:
                System.out.println("Score: 10/10");
                break;
            case 2:
                System.out.println("Score: 8/10");
                break;
            case 3:
                System.out.println("Score: 7/10");
                break;
            default:
                System.out.println("Score: 0/10");
        }
    }
}
public class Exercice_7_Bonus {
    public static void main(String[] args){
        RandomGame r=new RandomGame();
        r.play();
    }
}
