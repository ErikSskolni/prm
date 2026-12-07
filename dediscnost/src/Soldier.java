public class Soldier {

    private String name;
    private int power;
    private int armor;
    private int hp;

    //konstruktro
    public Soldier(String name, int power, int armor, int hp){

        this.name = name;

        this.hp = hp;


        if ((power < 0) || (armor < 0)) {
            throw new IllegalArgumentException("power a armor nesmi byt zaporny");

        }
        this.power = power;
        this .armor = armor;


    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getArmor() {
        return armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }
}
