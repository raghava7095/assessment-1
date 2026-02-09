// 5. Write a program to accept five numbers from the user and display the average of numbers.
import java.util.*;
public class Program5 {
    public static void solve(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 5 numbers : ");
        int sum = 0; 
        for(int i=1;i<=5;i++){
            int num = sc.nextInt();
            sum+=num;
        }
        System.out.println("Avg : " + (sum/5));
    }
    public static void main(String[] args) {
        solve();
    }
}
