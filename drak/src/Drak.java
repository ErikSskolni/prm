public class Drak {
    //atributy
    private int power;
    private int armor;
    private int mana;
    private int hp;

    //pomocne atributy tru leti, false neleti
    private boolean flying;

    //konstruktor
    public Drak(int power, int armor, int mana,int hp) {
        //kontrola power armor mana
        if ((power < 0) || (armor < 0) || (mana < 0)) {
            throw new IllegalArgumentException("power, armor, mana nesmi byt nula");
        }
        //kdyz to projde sem, tak power armor a mana jsou 0 a vice
        this.power = power;
        this.armor = armor;
        this.mana = mana;
        //hp nekontroluju -> zkopiruju
        this.hp = hp;
        //kazdy novy drak bude zacinat jako na zemi/neleti
        flying = false;
    }

    //gettery

    public int getPower() {
        //pokud drak letiu ma polovicni power
        if (getFlying() == true){
            return (power /2);
        } else {
            return power;
        }
    }

    public int getArmor() {
        //jestli drak leti ma dvojnasobny armor
        if (getFlying() == true) {
            return(armor * 2);
        } else {
            return armor;
        }
    }

    public int getMana() {
        return mana;
    }

    public int getHp() {
        return hp;
    }

    public boolean getFlying() {
        return flying;
    }

    //settery var 1 s vyjimkou


    public void setPower(int power) {
        if (power < 0) {
            //je to spatny power
            throw new IllegalArgumentException("Power nesmi byt zaporny");
        }
        //pokud to dojde sem power je ok
        this.power = power;
    }

    //settery var 2 bez vyjimky

    public void setArmor(int armor) {
        if (armor >= 0){
            //armor je ok -> upravim ho
            this.armor = armor;
        }
    }

    public void setMana(int mana) {
        if (mana >= 0){
            this.mana = mana;
        }
    }

    //hp se nekontroluji

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setFlying(boolean flying) {
        this.flying = flying;
    }

    //tostring
    @Override
    public String toString() {
        return "Ember Dragon: pwr: " + getPower() + "/arm: " + getArmor() + "/mana: " + getMana() + "/hp: " + getHp();
    }


    //prepinani letani
    public void flying() {
        //kontrola jestli drak zije
        if(getHp() > 0){
            //drak zije
            //kontrola aktualniho stavu
            if (getFlying() == true) {
                //aktualne leti -> pristavame
                setFlying(false);
                System.out.println("Drak pristal");
            } else {
                //aktualne neleti -> vzletame
                setFlying(true);
                System.out.println("Drak vzletl");

            }
        } else {
            //drak je mrtvy
            System.out.println("Mrtvy drak neleta");
        }
    }

    public void ignite(){
        //kontrola zivotu
        if (getHp() > 0) {
            //drak je zivy
            if (getMana() >= 6) {
                //man manu
                //vzplanu
                setArmor((int) (getArmor() * 1.25));
                //snizim manu
                setMana(getMana() - 6);
            } else {
                //nemam menu
                System.out.println("nedostatek many");
            }
        } else {
            //drak je mrtvy
            System.out.println("mrtvy drak uz nevzplane");
        }
    }

    public void fireBreath(Drak enemy){
        if(getHp() > 0) {
            //drak zije
            if (getMana() >= 7){
                //zije a mam manu
                System.out.println("plivu ohen");
                //snizime manu plivacovi
                setMana(getMana() - 7);
                //snizime hp nepriteli
                enemy.setHp(enemy.getHp() - 8);
            } else {
                //sice ziju ale nemam manu
                System.out.println("nemam dostatek many");
            }
        } else {
            //drak nezije
            System.out.println("Mrtvy drak neplive ohen");
        }
    }
}
