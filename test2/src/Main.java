public class Main {
    public static void main(String[] args) {
        AncientTiger at1 = null;
        try {
            at1 = new AncientTiger(10, 5, 10, 20);
        } catch(IllegalArgumentException e) {
            System.out.println("Neplatny tygr");
        }
        //test vzplanuti
        System.out.println(at1);
        at1.roar();
        System.out.println(at1);

        //test plivani ohne
        //cvicny cil
        AncientTiger at2 = new AncientTiger(15, 10, 5, 10);
        AncientTiger at3 = new AncientTiger(15, 20, 5, 10);
        //kontrolni vypis
        System.out.println(at1);
        System.out.println(at2);
        //nepovedeny utok
        at1.goForThroat(at2);
        System.out.println(at1);
        System.out.println(at2);
        //dobiju manu
        at1.setMana(10);
        at1.goForThroat(at2);
        System.out.println(at1);
        System.out.println(at2);
        //first strike
        at1.firstStrike(at2);
        System.out.println(at1);
        System.out.println(at2);
        //nepovedeny first strike
        at1.firstStrike(at3);
        System.out.println(at1);
        System.out.println(at3);

    }
}