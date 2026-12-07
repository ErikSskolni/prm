public class AncientTiger {

    private int power;
    private int armor;
    private int mana;
    private int hp;


    public AncientTiger(int power, int armor, int mana, int hp) {
        if((power < 0) || (armor < 0) || (mana < 0)) {
            throw new IllegalArgumentException("power, armor a mana nesmi byt zaporne");
        }
        this.power = power;
        this.armor = armor;
        this.mana = mana;
        this.hp = hp;
    }

    public int getPower() {
            return power;
    }

    public int getArmor() {
            return armor;
    }

    public int getMana() {
        return mana;
    }

    public int getHp() {
        return hp;
    }


    public void setPower(int power) {
        if(power < 0) {
            throw new IllegalArgumentException("Power nesmi byt zaporny");
        }
        this.power = power;
    }

    public void setArmor(int armor) {
        if(armor < 0) {
            throw new IllegalArgumentException("Armor nesmi byt zaporny");
        }
        this.armor = armor;
    }

    public void setMana(int mana) {
        if(mana < 0) {
            throw new IllegalArgumentException("Mana nesmi byt zaporna");
        }
        this.mana = mana;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }


    @Override
    public String toString() {
        return "Ancient Tiger - pwr: " + getPower() + " /arm: " + getArmor() +
                " /mana: " + getMana() + " /hp: " + getHp();
    }


    public void roar() {
        if(getHp() > 0) {
            if(getMana() >= 4) {
                setPower((int) (getPower() * 1.5));
                setMana(getMana() - 4);
                System.out.println("Roar");
            } else {
                System.out.println("Nedostatek many");
            }
        } else {
            System.out.println("Mrtvy tygr nezarve");
        }
    }

    public void goForThroat(AncientTiger enemy) {
        if(getHp() > 0) {
            if(getMana() >= 7) {
                System.out.println("Jdu po krku");
                setMana(getMana() - 7);
                enemy.setHp(enemy.getHp() - 6);
            } else {
                System.out.println("Nedostatek many");
            }
        } else {
            System.out.println("Mrtvy tygr neutoci");
        }
    }

    public void firstStrike(AncientTiger enemy) {
        if(getHp() > 0) {
            if (getPower() - enemy.getArmor() > 0){
                System.out.println("Utocim prvni");
                enemy.setHp(enemy.getHp()-(getPower() - enemy.getArmor()));
            } else {
                System.out.println("zaporna hodnota nelze provest first strike");
            }

        } else {
            System.out.println("Mrtvy tygr neutoci");
        }
    }
}