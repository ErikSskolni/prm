public class Main {
    public static void main(String[] args) {
        Charmander ch1 = new Charmander(15, 10, 12, 8);
        Pikachu p1 = new Pikachu(10, 15, 10, 10);

        System.out.println(ch1);
        System.out.println(p1);
        ch1.scratch(p1);

        System.out.println(ch1);
        System.out.println(p1);

        ch1.flame_tail(p1);
        System.out.println(ch1);
        System.out.println(p1);

        ch1.scratch(ch1);
        ch1.flame_tail(ch1);
    }
}