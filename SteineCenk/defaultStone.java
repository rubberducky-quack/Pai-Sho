package SteineCenk;

public class defaultStone extends abstractPlayStone {

    public defaultStone(String steinName, String farbe) {
        super(steinName, farbe);
    }

    @Override
    public void anzeigen() {
        System.out.println("default stein"+ getName() + ", Farbe: " + getfarbe());
    }

}
