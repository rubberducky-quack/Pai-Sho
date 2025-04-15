package SteineCenk;

public class abstractPlayStone implements playStoneMove {
    private String steinName;
    private String farbe;

    public abstractPlayStone(String steinName, String farbe) {
        this.steinName = steinName;
        this.farbe = farbe;
    }


    @Override
    public String getfarbe() {
        return farbe;
    }

    @Override
    public String getName() {
        return steinName;
    }

    @Override
    public void anzeigen() {
        System.out.println("Stein " + steinName + " farbe: " + farbe);
    }

    @Override
    public void moveStone() {


    }
}
