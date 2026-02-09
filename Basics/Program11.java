// 1. Write a program to consider command line arguments num, length as inputs (where length is optional) if you won't get that use default number as length.
// import java.util.*;
public class Program11{
    public static void main(String[] args){
        int num = Integer.parseInt(args[0]);
        int len;
        if(args.length < 2){
            len = num;
        }
        else{
            len = Integer.parseInt(args[1]);
        }
        for(int i=0;i<len;i++){
        System.out.print(num+" ");}
    }
}