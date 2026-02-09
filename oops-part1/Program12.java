// 12. Create a class(Product) to store details of a product and provide required methods with the details prod_id,   prod_name, price,quantity_on_hand
// Methods are:  init(prod_id,prod_name, price)
//               getNetPrice() (returns the price after adding 12% tax)
//               purchase()
//               sell()

class Product {

    int product_id;
    String product_name;
    double pri;
    int quantity_on_hand;

    public void init(int prod_id, String prod_name, int price) {
        product_id = prod_id;
        product_name = prod_name;
        pri = price;
        quantity_on_hand = 0;
    }

    public double getNetprice() {
        return pri + (pri * 0.12);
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

public class Program12 {

    public static void main(String[] args) {
        Product p;
        p = new Product();
        p.init(101, "Mobile", 2200);
        double netPrice = p.getNetprice();
        System.out.println("Netprice : " + netPrice);
        p.purchase(20);
        p.sell(10);
    }
}
