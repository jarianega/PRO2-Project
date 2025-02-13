package ex2;

public class ElApp extends Item {
    public ElApp(double netprice, String name) {
        super(netprice, name);
    }

    @Override
    public double calcVAT() {
        double vat = getNetprice() * 0.3;
        if(vat < 3){
            return 3;
        }
        return vat;
    }
}
