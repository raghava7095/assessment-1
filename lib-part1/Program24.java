// 24. Go to the previous classes and override equals(), toString(), hashCode().
import java.util.*;
class Product{
    int id;
    String name;
    Product(int id,String name){
        this.id=id;
        this.name=name;
    }
    @Override
    public String toString(){
        return "Name : "+name + " , Id : " + id;
    }
    @Override
    public boolean equals(Object obj){
        if(this==obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product p = (Product) obj;
        return id == p.id &&
               Objects.equals(name, p.name);
    }
    @Override
    public int hashCode(){
        return Objects.hash(id,name);
    }
}
public class Program24{
    public static void main(String[] args){
        Product p1 = new Product(101, "Mobile");
        Product p2 = new Product(101, "Mobile");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p1.equals(p2));
        HashSet<Product> set = new HashSet<>();
        set.add(p1);
        set.add(p2);
        for (Product p : set) {
            System.out.println(p);
        }
    }
}