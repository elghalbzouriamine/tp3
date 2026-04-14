class Point{
    int x;
    int y;
    public Point(){
        this.x=0;
        this.y=0;
    }
    public Point(int x, int y){
        this.x=x;
        this.y=y;

    }
    public void affiche(){
        System.out.println("la valeur de x est "+x);
        System.out.println("la valeur de y est "+y);
    }
    public void deplacer(int a, int b){
        x=x+a;
        y=y+b;
        System.out.println("the new value of x is "+x);
        System.out.println("the new value of y is "+y);
    }
    public double distance(){
        return Math.sqrt(x*x +y*y);
    }
    public double distanceDeuxPoints(int x1,int y1){
        return Math.sqrt((x-x1)*(x-x1) + (y-y1)*(y-y1));

    }
}

public class Exercice_1 {
    public static void main(String[] args){

        Point p=new Point( );
        p.x=22;
        p.y=55;
        p.affiche();
        p.deplacer(2,6);
        System.out.println("la distance par rapport a l'origine est: "+p.distance());
        System.out.println("la distance entre deux points est: "+p.distanceDeuxPoints(24,85));

    }
}
