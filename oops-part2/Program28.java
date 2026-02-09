// 28. Design classes that need to sort a collection of Product objects either by product name or by price.
import java.util.*;
class Product{
    String name;
    double price;
    public Product(String name,double price){
        this.name = name;
        this.price = price;
    }
    @Override
    public String toString(){
        return name + " - " + price ;
    }
}
class SortByName implements Comparator<Product>{
    @Override
    public int compare(Product p1 ,Product p2){
        return p1.name.compareTo(p2.name);
    }
}
class SortByPrice implements Comparator<Product>{
    @Override
    public int compare(Product p1 ,Product p2){
        return Double.compare(p1.price,p2.price);
    }
}
public class Program28{
    public static void main(String[] args){
        List<Product>products = new ArrayList<>();
        Product product1 = new Product("Laptop",20000);
        Product product2 = new Product("Watch",3500);
        Product product3 = new Product("Mobile",10000);
        
        products.add(product1);
        products.add(product2);
        products.add(product3);

        Collections.sort(products,new SortByName());
        System.out.println("Sort By name : ");
        for(Product p : products){
            System.out.print(p+" ");
        }
        System.out.println();
        Collections.sort(products,new SortByPrice());
        System.out.println("Sort By Price : ");
        for(Product p : products){
            System.out.print(p+" ");
        }
        System.out.println();
    }
}