// 25. Write a program to accept names until the END is given and display all the names separated by '-'.
import java.util.*;
public class Program25{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String result = "";
        while(true){
            String name = sc.next();
            if (name.equals("END")) {
                break;
            }
            if (!result.isEmpty()) {
                result += "-";
            }
            result += name;
        }
        System.out.println(result);
    }
}
