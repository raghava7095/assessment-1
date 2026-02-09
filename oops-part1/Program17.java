//  17. Create classes to store details for two different types of Products,
//    a) ImportedProducts which have import duty.
//    b) DiscountedProducts which have a discount rate.
// All products have name and base_price.Create required Constructors and following methods: print(), getNetPrice(), setPrice(), setImportDuty(), setDiscountRate() also experiment with upcasting and downcasting.
class Product{
    String name;
    float base_price;
    Product(){
        this.name="unknown";
        this.base_price=0;
    }
    Product(String name,float base_price){
        this.name=name;
        this.base_price=base_price;
    }
    public void print(){
        System.out.println("Name : "+name);
        System.out.println("Base Price : "+base_price);
    }
    public float getNetPrice(){
        return base_price;
    }
    public void setPrice(float price){
        this.base_price = price;
    }
}
class ImportedProduct extends Product{
    float importDuty;
    ImportedProduct(String name, float basePrice, float importDuty) {
        super(name, basePrice);
        this.importDuty = importDuty;
    }
    public void setImportDuty(float importDuty) {
        this.importDuty = importDuty;
    }
    @Override
    public float getNetPrice() {
        return base_price + (base_price * importDuty / 100);
    }
}
class DiscountedProduct extends Product{
    float discount;
    DiscountedProduct(String name,float base_price,float discount) {
        super(name,base_price);
        this.discount=discount;
    }
    public void setDiscountRate(float discount){
        this.discount = discount;
    }
    @Override
    public float getNetPrice(){
        return base_price-(base_price*discount/100);
    }
}
public class Program17{
    public static void main(String[] args){
        Product p1 = new ImportedProduct("iPhone", 100000, 20);
        Product p2 = new DiscountedProduct("Laptop", 60000, 10);
        p1.print();
        p2.print();
        System.out.println("Imported Product Net Price : " + p1.getNetPrice());
        System.out.println("Discounted Product Net Price : " + p2.getNetPrice());
    }
} 