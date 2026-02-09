import java.util.*;
public class TestCollections{
    public static void main(String[] args){
        Set<Integer> s = new HashSet<>();
        s.add(4);
        s.add(3);
        s.add(5);
        s.add(2000);
        s.add(1);
        s.add(1000);
        s.add(15);
        s.add(12);
        s.add(8);
        s.add(7);
        System.out.println(s);
    } 
}