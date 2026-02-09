// 9. Write a program to create a function that takes a set of integers and returns the largest of integers.
import java.util.*;
public class Program9{
    public static int solve(int arr[],int n){
        int large = arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]>large){
                large = arr[i];
            }
        }
        return large;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int ans = solve(arr,n);
        System.out.println(ans);
    }
}