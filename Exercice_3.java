class Etudiant{
    String cne;
    float note;
    public Etudiant(String cne, float note) {
        this.cne = cne;
        this.note = note;
    }
    String to_String(){
        return String.valueOf(note);
    }
    public boolean estAdmis() {
        return note >= 12;
    }

}
public class Exercice_3 {
    public static void main(String[] args) {
        Etudiant e1 = new Etudiant("S130200695", 6);
        Etudiant e2 = new Etudiant("S458652437", 16);

        System.out.println("Admis ? " + e1.estAdmis());

        System.out.println("Admis ? " + e2.estAdmis());
    }

}
