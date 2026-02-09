// 27. Write a program to create an interface called account operation with methods deposit(), getBalance().Implement this interface in Account class.
interface AccountOperation{
    void deposit(int amount);
    int getBalance();
}
class Account implements AccountOperation{
    int amount;
    public Account(int amount){
        this.amount = amount;
    }
    @Override
    public void deposit(int amount){
        this.amount += amount;
    }
    @Override
    public int getBalance(){
        return amount;
    }
}
public class Program27{
    public static void main(String[] args){
        AccountOperation a = new Account(200);
        a.deposit(1000);
        int amountValue = a.getBalance();
        System.out.println("total amount : " + amountValue);
    }
}