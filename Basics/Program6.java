// 6. Write a program to accept the number and display the largest factor other than the number.
import java.util.*;
public class Program6 {
    public static void solve(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int largest_factor = 1;
        for(int i=num-1;i>=0;i--){
            if(num%i==0){
                largest_factor=i;
                break;
            }
        }
        System.out.println(largest_factor);
    }
    public static void main(String[] args) {
        solve();
    }
}