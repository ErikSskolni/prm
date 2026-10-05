public class Main {
    public static void main(String[] args) {
        RotKuz k1 = new RotKuz(2, 4);
        System.out.println(k1);
        RotKuz k2 = new RotKuz(-4, 5);
        System.out.println(k2);
        System.out.println("polomer kuzelu je: " + k1.getPolomer());
        System.out.println("vyska kuzelu je: " + k1.getVyska());
        k2.setPolomer(45);
        System.out.println(k2);
        k2.setVyska(45);
        System.out.println("Povrch kuzelu o polomeru: " + k1.getPolomer() + " a vysce: " + k1.getVyska() + "je: " + k1.povrch());
        System.out.println("Objem kuzelu o polomeru: " + k1.getPolomer() + " a vysce: " + k1.getVyska() + "je: " + k1.objem());
        System.out.println("Strana kuzelu o polomeru: " + k1.getPolomer() + " a vysce: " + k1.getVyska() + "je: " + k1.strana());

    }
}
