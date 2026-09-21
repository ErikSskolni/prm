package tridy;

public class Teststudent{
    public static void main(String[] args) {
        //vytvorime instanci studenta
        Student s1 = new Student("Franta", "Voprsalek", 18, true);

        //vypis atributu do konzole 
        System.out.println("jmeno: " + s1.name);
        System.out.println("prijmeni: " + s1.surname);
        System.out.println("vek: " + s1.age);
        System.out.println("pohlavi: " + s1.sex);
    }
}