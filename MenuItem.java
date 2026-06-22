abstract class MenuItem {
    protected String kode;
    protected String nama;
    protected double harga;

    public MenuItem(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public abstract double hitungPajak();
    public abstract int getMaxQty();

    public double getHargaDenganPajak() {
        return harga + hitungPajak();
    }
}

class Minuman extends MenuItem {

    public Minuman(String kode, String nama, double harga) {
        super(kode, nama, harga);
    }

    @Override
    public double hitungPajak() {
        if (harga < 50) return 0;
        else if (harga <= 55) return harga * 0.08;
        else return harga * 0.11;
    }

    @Override
    public int getMaxQty() {
        return 3;
    }
}

class Makanan extends MenuItem {

    public Makanan(String kode, String nama, double harga) {
        super(kode, nama, harga);
    }

    @Override
    public double hitungPajak() {
        if (harga > 50) return harga * 0.08;
        else return harga * 0.11;
    }

    @Override
    public int getMaxQty() {
        return 2;
    }
}