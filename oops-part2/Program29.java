// 29. Accept five strings which contain numbers and display the total for those numbers. Make your program fault tolerant.
import java.util.*;
public class Program29{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        List<String>numbers = new ArrayList<>();
        System.out.println("Enter no of number strings :");
        int n  = sc.nextInt();
        for(int i=0;i<n;i++){
            numbers.add(sc.next());
        }
        int sum = 0;
        for(int i=0;i<n;i++){
            try {
                sum += (Integer.parseInt(numbers.get(i)));
            } 
            catch (Throwable e) {
                System.out.println("Enter the number in correct format for : " + numbers.get(i));
            }
        }
        System.out.println("Total Sum : " + sum);
    }
}