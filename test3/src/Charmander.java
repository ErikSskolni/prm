public class Charmander extends Pokemon {
    //atributy navic
    private int fire;

    //konstruktor
    public Charmander(int fire, int hp, int attack, int defense)  {
        //vyuzijeme konstruktor predka
        super(hp, attack, defense);
        //kontrola nove vlastnosti
        if(fire < 0) {
            throw new IllegalArgumentException("Fire nesmi byt zaporny");
        }
        //electric je ok
        this.fire = fire;
        //kontrolni vypis
        System.out.println("Volim si tebe Charmandre");
    }

    //getter a setter na electric
    public int getFire() {
        return fire;
    }

    public void setFire(int fire) {
        if(fire >= 0) {
            //electric je ok -> zmenim ho
            this.fire = fire;
        }
    }

    //toString
    @Override
    public String toString() {
        //vyuzivame toString z Pokemon
        String vypis = "Charander - " + super.toString();
        if(getHp() > 0) {
            vypis += " / fire: " + getFire();
        }
        //vratime vypis
        return vypis;
    }

    //spec. schopnosti
    public void scratch(Pokemon enemy) {
        //kontrola
        if((getHp() > 0) && (enemy.getHp() > 0) && (!this.equals(enemy))) {
            //oba dva zijeme a neutocim sam na sebe
            //kontrola electric
            if(getFire() >= 2) {
                //mam fire
                System.out.println(this + " skrabl: " + enemy);
                //odectu fire
                setFire(getFire() - 2);
                //odectu nepriteli zivoty
                enemy.setHp(enemy.getHp() - 3);
            } else {
                //nemam fire -> nekouzlim
                System.out.println("Nedostatek fire");
            }
        } else {
            System.out.println("Nelze skrabnout");
        }
    }

    public void flame_tail(Pokemon enemy) {
        //kontrola
        if((getHp() > 0) && (enemy.getHp() > 0) && (!this.equals(enemy))) {
            //oba dva ziji a neutocim sam na sebe -> pouzijeme el. pest
            if (getFire() >= 8)
            System.out.println(this + " ohnivy ocas: " + enemy);
            setFire(getFire() - 8);
            //odectu hp
            enemy.setHp(enemy.getHp() - 10);
        } else {
            System.out.println("Nelze pouzit ohnivy ocas");
        }
    }
}