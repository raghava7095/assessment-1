// 4. Write a program to accept the day of a week and the number of hours worked and calculate the wage.
// Conditions:
//      1,2,3 —>  Rs200/ hour
//         4,5  —> Rs400 / hour
//            6  —> Rs600 / hour
//            7  —> Rs800 / hour
//         1 to 7 is Monday to Friday.
//    If the total amount exceeds Rs2000 then there will be a bonus of 10%.  (Use Switch Expression)
import java.util.*;
public class Program4{
    public static void solve(){
        Scanner sc = new Scanner(System.in);
        int day,hours;
        System.out.print("enter day and hours : ");
        day=sc.nextInt();
        hours=sc.nextInt();
        int wage = 0;
        switch (day) {
            case 1,2,3 -> wage = hours*200;
            case 4,5 -> wage = hours*400;
            case 6 -> wage = hours*600;
            case 7 -> wage = hours*800;
            default -> {
            }
        }
        if(wage>2000) wage = wage+((wage*10)/100);
        System.out.println(wage);
    }
    public static void main(String[] args){
        solve();
    }
}
