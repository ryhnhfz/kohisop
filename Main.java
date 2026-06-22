import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Order> orders = new ArrayList<>();

        System.out.println("===== SELAMAT DATANG DI KOHISOP =====");

        DataMenu.tampilkanMenu();

        while (true) {
            try {
                System.out.print("\nMasukkan kode menu (CC untuk batal / 0 untuk selesai): ");
                String kode = input.nextLine();

                if (kode.equalsIgnoreCase("CC")) {
                    System.out.println("Pesanan dibatalkan.");
                    return;
                }

                if (kode.equals("0")) {
                    break;
                }

                MenuItem item = DataMenu.cariKode(kode);

                if (item == null) {
                    System.out.println("Kode tidak valid!");
                    continue;
                }

                System.out.print("Jumlah (default 1): ");
                String qtyInput = input.nextLine();

                int qty = 1;

                if (!qtyInput.isEmpty()) {
                    qty = Integer.parseInt(qtyInput);
                }

                if (qty == 0) {
                    System.out.println("Item dilewati.");
                    continue;
                }

                if (qty < 0 || qty > item.getMaxQty()) {
                    System.out.println("Qty maksimal untuk item ini: " + item.getMaxQty());
                    continue;
                }

                orders.add(new Order(item, qty));

            } catch (Exception e) {
                System.out.println("Input salah!");
            }
        }

        if (orders.isEmpty()) {
            System.out.println("Tidak ada pesanan.");
            return;
        }

        Currency currency = pilihCurrency(input);
        PaymentChannel payment = pilihPayment(input);

        Receipt.cetak(orders, payment, currency);
    }

    public static Currency pilihCurrency(Scanner input) {

        while (true) {
            System.out.println("\nPilih Mata Uang:");
            System.out.println("1. IDR");
            System.out.println("2. USD");
            System.out.println("3. JPY");
            System.out.println("4. MYR");
            System.out.println("5. EUR");

            System.out.print("Pilihan: ");
            String pilih = input.nextLine();

            switch (pilih) {
                case "1": return new IDR();
                case "2": return new USD();
                case "3": return new JPY();
                case "4": return new MYR();
                case "5": return new EUR();
                default:
                    System.out.println("Pilihan salah!");
            }
        }
    }

    public static PaymentChannel pilihPayment(Scanner input) {

        while (true) {
            System.out.println("\nPilih Pembayaran:");
            System.out.println("1. Tunai");
            System.out.println("2. QRIS");
            System.out.println("3. EMoney");

            System.out.print("Pilihan: ");
            String pilih = input.nextLine();

            switch (pilih) {
                case "1": return new Tunai();
                case "2": return new QRIS();
                case "3": return new EMoney();
                default:
                    System.out.println("Pilihan salah!");
            }
        }
    }
}