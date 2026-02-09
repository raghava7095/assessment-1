// 20. Write a program to accept a string from the user and display it vertically. use nextLine() to read a string from the user.
import java.util.*;
public class Program20{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        for(char c:str.toCharArray()){
            System.out.println(c);
        }
    }
}