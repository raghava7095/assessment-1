// 10. Write a program to create a function that takes multiple numbers and displays common factors.
import java.util.*;
public class Program10{
    public static void solve(int arr[],int n){
        int mini = arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]<mini){
                mini = arr[i];
            }
        }
        for(int i=1;i<=mini;i++){
            boolean flag = true;
            for(int num : arr){
                if(num%i!=0){
                    flag=false;
                }
            }
            if(flag){
                System.out.print(i+" ");
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        solve(arr,n);
    }
}