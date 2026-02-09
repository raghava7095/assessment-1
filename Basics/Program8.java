// Write a program to create an array of 5 elements and store values into it by taking them from the keyboard and display them in reverse order.
import java.util.*;
public class Program8{
    public static int[] solve(int n,int[] arr){
        int ans[] = new int[n];
        for(int i=n-1;i>=0;i--){
            ans[n-i-1] = arr[i];
        }
        return ans;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //int ans[]=new int[n];
        int ans[]=solve(n,arr);
        for(int i=0;i<n;i++){
            System.out.print(ans[i]+" ");
        }
    }
}