// 30. Go back to all classes and handle exceptions.
public class Program30{
    public static void main(String[] args){
        int n = 0;
        try{
        if(2%n==0){
            System.out.println("Sucess");
        }}
        catch(ArithmeticException e){
            throw new ArithmeticException("Divide by zero");
        }
        finally{
            System.out.println("I will be executed at any point of time");
        }
    }
}