public class Invoice implements Payable {

    String productName;
    int quantity;
    int pricePerItem;

    public Invoice(String productName, int quantity, int pricePerItem) {

        this.productName = productName;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;

    }

    public int getPayableAmount() {

        return quantity * pricePerItem;

    }

    public void display() {

        System.out.println("Nama Barang : " + productName);
        System.out.println("Jumlah      : " + quantity);
        System.out.println("Harga       : " + pricePerItem);
        System.out.println("Total       : " + getPayableAmount());

    }
}