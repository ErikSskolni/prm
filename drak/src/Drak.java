public class Drak {
    //atributy
    private int power;
    private int armor;
    private int mana;
    private int hp;

    //konstruktor
    public Drak(int power, int armor, int mana,int hp) {
        if (power < 0) {
            //power je spatne -> default
            this.power = 0;
        } else {
            //power je ok -> zkontroluj
            this.power = power;
        }
        if (armor < 0) {
            //armor je spatne -> default
            this.power = 0;
        } else {
            //armor je ok -> zkontroluj
            this.armor = armor;
        }
        if (mana < 0) {
            //mana je spatne -> default
            this.mana = 0;
        } else {
            //mana je ok -> zkontroluj
            this.mana = mana;
        }
        //hp nekontroluju -> zkopiruju
        this.hp = hp;
    }
}
