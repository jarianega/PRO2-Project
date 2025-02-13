package ex2;

public class AlcoBevAdapter extends Item {
    private AlcoBev alcoBev;

    public AlcoBevAdapter(double netprice, String name) {
        super(netprice, name);
        alcoBev = new AlcoBev(netprice,name);
    }

    @Override
    public double calcVAT() {
        return alcoBev.getVat();
    }
}
