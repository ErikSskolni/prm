

public class Student {
    
    //vlastnosti / atributy / data / fields
    //modifikator pristupu
    private String name;
    private String surname;
    private int age;
    private boolean sex;

    //metody
    //konstruktor
    public Student(String name, String surname, int age, boolean sex){
        this.name = name;
        this.surname = surname;
        if(age < 0) {
            //je to spatny vek -> dame default
            age = 0;
        } else {
            this.age = age;
        }
        this.sex = sex;
    }

    public static void main(String[] args) {
        //vytvorime instanci studenta
        Student s1 = new Student("Franta", "Voprsalek", 18, true);

        //vypis atributu do konzole 
        System.out.println("jmeno: " + s1.name);
        System.out.println("prijmeni: " + s1.surname);
        System.out.println("vek: " + s1.age);
        System.out.println("pohlavi: " + s1.sex);
    }
    /* 
    public static void main(String[] args) {
        //vytvoreni instance moji tridy
        Student s1 = new Student();
        //zapis do atributu instance 
        s1.name = "Franta";
        s1.surname = "Voprsalek";
        //vypis atributu do konzole 
        System.out.println(s1.surname);
    }
    */
}