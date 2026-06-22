import java.util.ArrayList;

class Receipt {

    public static void cetak(ArrayList<Order> orders,
                             PaymentChannel payment,
                             Currency currency) {

        double subtotal = 0;
        double pajak = 0;

        System.out.println("\n========== KUITANSI KOHISOP ==========");
        System.out.println();

        System.out.printf("%-5s %-35s %-5s %-10s\n",
                "Kode", "Nama", "Qty", "Total");

        for (Order o : orders) {
            System.out.printf("%-5s %-35s %-5d %-10.2f\n",
                    o.getItem().getKode(),
                    o.getItem().getNama(),
                    o.getQty(),
                    o.getSubtotal());

            subtotal += o.getSubtotal();
            pajak += o.getTotalPajak();
        }

        double sebelum = subtotal + pajak;
        double sesudah = payment.hitungTotal(sebelum);

        System.out.println("------------------------------------------");
        System.out.println("Subtotal      : " + currency.format(subtotal));
        System.out.println("Pajak         : " + currency.format(pajak));
        System.out.println("Sebelum Diskon: " + currency.format(sebelum));
        System.out.println("Metode Bayar  : " + payment.getNama());
        System.out.println("Diskon        : " + (payment.getDiskon() * 100) + "%");
        System.out.println("Admin Fee     : " + currency.format(payment.getAdminFee()));
        System.out.println("Total Bayar   : " + currency.format(sesudah));

        System.out.println();
        System.out.println("Terima kasih dan silakan datang kembali");
        System.out.println("========================================");
    }
}