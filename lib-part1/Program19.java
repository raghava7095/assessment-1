// 19. Write a program to create an array of 10 elements, fill it with random no's and display array elements which are greater than average of array.
//import java.util.*;
public class Program19{
    public static void main(String[] args){
        int arr[] = new int[10];
        int sum = 0;
        for(int i=0;i<10;i++){
            arr[i] = 1+(int)(Math.random()*100);
            sum+=arr[i];
        }
        System.out.println("Sum :"+sum);
        int avg = sum/10;
        System.out.println("Avg : "+avg);
        System.out.print("Actual Array : ");
        for(int num:arr){
            System.out.print(num+" ");
        }
        System.out.println();
        System.out.print("Array elements greater than avg : ");
        for(int num : arr){
            if(num>avg){
                System.out.print(num+" ");
            }
        }
        System.out.println();
    }
}