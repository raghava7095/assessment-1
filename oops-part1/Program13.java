// 13. Introduce multiple constructors in Product class.

class Product {

    int prod_id;
    String prod_name;
    double price;
    int quantity_on_hand;

    Product() {
        this.prod_id = 0;
        this.prod_name = "unknown";
        this.price = 0.0;
        quantity_on_hand = 0;
    }

    Product(int prod_id, String prod_name, int price) {
        this.prod_id = prod_id;
        this.prod_name = prod_name;
        this.price = price;
        quantity_on_hand = 0;
    }

    public double getNetprice() {
        return price + (price * 0.12);
    }

    public void purchase(int qty) {
        quantity_on_hand += qty;
    }

    public void sell(int qty) {
        if (quantity_on_hand >= qty) {
            quantity_on_hand -= qty;
            System.out.println("Remaining qty : " + quantity_on_hand);
        } else {
            System.out.println("Not enough qty");
        }
    }
}

public class Program13 {

    public static void main(String[] args) {
        Product p1 = new Product();
        double netPrice = p1.getNetprice();
        Product p2 = new Product(101, "Watch", 2500);
        double netPrice1 = p2.getNetprice();
        System.out.println("Netprice : " + netPrice);
        System.out.println("Netprice : " + netPrice1);
        p1.purchase(20);
        p1.sell(10);
        p2.purchase(15);
        p2.sell(10);
    }
}
