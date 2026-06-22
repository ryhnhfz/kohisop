abstract class PaymentChannel {
    protected String nama;

    public PaymentChannel(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public abstract double getDiskon();
    public abstract double getAdminFee();

    public double hitungTotal(double subtotal) {
        return subtotal - (subtotal * getDiskon()) + getAdminFee();
    }
}

class Tunai extends PaymentChannel {

    public Tunai() {
        super("Tunai");
    }

    @Override
    public double getDiskon() {
        return 0;
    }

    @Override
    public double getAdminFee() {
        return 0;
    }
}

class QRIS extends PaymentChannel {

    public QRIS() {
        super("QRIS");
    }

    @Override
    public double getDiskon() {
        return 0.05;
    }

    @Override
    public double getAdminFee() {
        return 0;
    }
}

class EMoney extends PaymentChannel {

    public EMoney() {
        super("EMoney");
    }

    @Override
    public double getDiskon() {
        return 0.07;
    }

    @Override
    public double getAdminFee() {
        return 20;
    }
}