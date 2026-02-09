// 21. Write a program to accept a string that contains marks separated by commas and display total.
import java.util.*;
public class Program21{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String[] arr = str.split(",");
        int sum = 0;
        for(String num : arr){
            sum+=(Integer.parseInt(num));
        }
        System.out.println(sum);
    }
}