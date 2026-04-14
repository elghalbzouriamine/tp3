import java.util.*;
class NombreComplex {
    double imag;
    double real;
    NombreComplex(double real,double imag){
        this.imag=imag;
        this.real=real;
    }

NombreComplex addition(NombreComplex n1){
        double r=this.real+n1.real;
        double img=n1.imag+this.imag;
        return new NombreComplex(r,img);
}
NombreComplex multiplication( NombreComplex n2){
    double realPart = this.real * n2.real - this.imag * n2.imag;
    double imagPart = this.real * n2.imag + this.imag * n2.real;
    return new NombreComplex(realPart,imagPart);
}

void afficher(){
    System.out.println(this.imag);
    System.out.println(this.real);

    }
}


public class Exercice_4 {
    public static void main(String[] args){
        NombreComplex n1=new NombreComplex(12,55);
        NombreComplex n2=new NombreComplex(45,86);
        NombreComplex add = n1.addition(n2);
        System.out.println("l'addition: " + add.real + " + " + add.imag + "i");
        NombreComplex mult = n1.multiplication(n2);
        System.out.println("multiplication: " + mult.real + " + " + mult.imag + "i");
        n1.afficher();
        n2.afficher();

    }
}
