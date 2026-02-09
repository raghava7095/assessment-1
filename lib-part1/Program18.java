// 18. Write a program to guess the random number in three attempts. The range is (1 to 25).
import java.util.*;
public class Program18{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = 1+(int)(Math.random()*25);
        int attempts = 3;
        System.out.println("Welcome to number guessing game !!!");
        System.out.println("You have "+attempts+" attempts to win ! ");
        boolean won = false;
        for(int i=1;i<=attempts;i++){
            System.out.println("Guess "+i +" : ");
            int guess = sc.nextInt();
            if(guess==num){
                won=true;
                System.out.println("you won");
                break;
            }
            else if(guess>num){
                System.out.println("Your guess is larger than number");
            }
            else{
                System.out.println("Your guess is smaller than number");
            }
        }
        if(!won){
            System.out.println("Try other time ! you lost !!!");
        }
        System.out.println("The number is : "+num);
    }
}