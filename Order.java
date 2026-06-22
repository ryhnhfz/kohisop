class Order {
    private MenuItem item;
    private int qty;

    public Order(MenuItem item, int qty) {
        this.item = item;
        this.qty = qty;
    }

    public MenuItem getItem() {
        return item;
    }

    public int getQty() {
        return qty;
    }

    public double getSubtotal() {
        return item.getHarga() * qty;
    }

    public double getTotalPajak() {
        return item.hitungPajak() * qty;
    }

    public double getTotalDenganPajak() {
        return getSubtotal() + getTotalPajak();
    }
}