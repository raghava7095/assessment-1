// 7. Write a program to accept the number and display the number in reverse order.
import java.util.*;
public class Program7 {
    public static int solve(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        int rev = 0;
        while(num>0){
            int rem = num%10;
            rev=rev*10+rem;
            num=num/10;
        }
        return rev;
    }
    public static void main(String[] args) {
        int rev = solve();
        System.out.println("Reversed nber : " + rev);
    }
}