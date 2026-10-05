public class RotKuz {
    private float vyska;
    private float polomer;
    //private float strana = (float) Math.sqrt(polomer * polomer + vyska * vyska);

    public RotKuz(float polomer, float vyska) {
        if(polomer <= 0) {
            this.polomer = 1;
        } else {
            this.polomer = polomer;
        }
        if (vyska <= 0) {
            this.vyska = 1;
        } else {
            this.vyska = vyska;
        }
    }


    public float getPolomer() {
        return polomer;
    }

    public float getVyska() {
        return vyska;
    }

    public void setPolomer(float polomer) {
        if (polomer > 0) {
            this.polomer = polomer;
        }
    }

    public void setVyska(float vyska) {
        if (vyska > 0) {
            this.vyska = vyska;
        }
    }

    @Override public String toString() {
        String vysl = "rotacni kuzel o polomeru: " + getPolomer() + " a vysce " + getVyska();
        return vysl;
    }

    public float strana() {
        return (float) Math.sqrt(polomer * polomer + vyska * vyska);
    }
    public float povrch() {
        float strana = strana();
        return (float) (Math.PI * polomer * (polomer + strana));
    }
    public float objem() {
        return (float) ((Math.PI * polomer * polomer * vyska)/3);
    }
}
