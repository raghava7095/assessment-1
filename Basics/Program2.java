// 2.Write a program to print all even numbers between 1 to 50.
// import java.util.*;

public class Program2 {

    public static void solve() {
        // Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 50; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {
        solve();
    }
}
