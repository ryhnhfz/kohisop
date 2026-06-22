abstract class Currency {
    protected String kode;
    protected String simbol;

    public Currency(String kode, String simbol) {
        this.kode = kode;
        this.simbol = simbol;
    }

    public String getKode() {
        return kode;
    }

    public String getSimbol() {
        return simbol;
    }

    public abstract double dariIDR(double nominal);

    public String format(double nominalIDR) {
        return simbol + String.format("%.2f", dariIDR(nominalIDR));
    }
}

class IDR extends Currency {

    public IDR() {
        super("IDR", "Rp ");
    }

    @Override
    public double dariIDR(double nominal) {
        return nominal;
    }
}

class USD extends Currency {

    public USD() {
        super("USD", "$ ");
    }

    @Override
    public double dariIDR(double nominal) {
        return nominal / 15.0;
    }
}

class JPY extends Currency {

    public JPY() {
        super("JPY", "¥ ");
    }

    @Override
    public double dariIDR(double nominal) {
        return nominal * 10.0;
    }
}

class MYR extends Currency {

    public MYR() {
        super("MYR", "RM ");
    }

    @Override
    public double dariIDR(double nominal) {
        return nominal / 4.0;
    }
}

class EUR extends Currency {

    public EUR() {
        super("EUR", "€ ");
    }

    @Override
    public double dariIDR(double nominal) {
        return nominal / 14.0;
    }
}