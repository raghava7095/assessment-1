// 3. Write a program to print a table for number 15 with length 10.(use printf)
import java.util.*;
public class Program3 {
    public static void solve(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println( num + " x " + i + " = " + num*i);
        }
    }
    public static void main(String[] args) {
        solve();
    }
}
