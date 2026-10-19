public class Main {
    public static void main(String[] args) {
        Drak ed1 = null;
        try {
            ed1 = new Drak(10,5,10,20);
        } catch (IllegalArgumentException e){
            System.out.println("neplatny drak");
        }
        System.out.println(ed1);
        ed1.ignite();
        System.out.println(ed1);
    }
}