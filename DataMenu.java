import java.util.ArrayList;

class DataMenu {

    public static ArrayList<MenuItem> getSemuaMenu() {
        ArrayList<MenuItem> list = new ArrayList<>();

        // MINUMAN
        list.add(new Minuman("A1", "Caffe Latte", 46));
        list.add(new Minuman("A2", "Cappuccino", 46));
        list.add(new Minuman("E1", "Caffe Americano", 37));
        list.add(new Minuman("E2", "Caffe Mocha", 55));
        list.add(new Minuman("E3", "Caramel Macchiato", 59));
        list.add(new Minuman("E4", "Asian Dolce Latte", 55));
        list.add(new Minuman("E5", "Double Shots Iced Shaken Espresso", 50));
        list.add(new Minuman("B1", "Freshly Brewed Coffee", 23));
        list.add(new Minuman("B2", "Vanilla Sweet Cream Cold Brew", 50));
        list.add(new Minuman("B3", "Cold Brew", 44));

        // MAKANAN
        list.add(new Makanan("M1", "Petemania Pizza", 112));
        list.add(new Makanan("M2", "Mie Rebus Super Mario", 35));
        list.add(new Makanan("M3", "Ayam Bakar Goreng Rebus Spesial", 72));
        list.add(new Makanan("M4", "Soto Kambing Iga Guling", 124));
        list.add(new Makanan("S1", "Singkong Bakar A La Carte", 37));
        list.add(new Makanan("S2", "Ubi Cilembu Bakar Arang", 58));
        list.add(new Makanan("S3", "Tempe Mendoan", 18));
        list.add(new Makanan("S4", "Tahu Bakso Extra Telur", 28));

        return list;
    }

    public static MenuItem cariKode(String kode) {
        for (MenuItem item : getSemuaMenu()) {
            if (item.getKode().equalsIgnoreCase(kode)) {
                return item;
            }
        }
        return null;
    }

    public static void tampilkanMenu() {
        System.out.println("===== DAFTAR MENU =====");
        for (MenuItem item : getSemuaMenu()) {
            System.out.printf("%-3s %-40s %.0f\n",
                    item.getKode(),
                    item.getNama(),
                    item.getHarga());
        }
    }
}