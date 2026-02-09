// 31. Create an insufficientBalanceException Class with the message "Insufficient Balance X for withdrawal of Y".
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(int balance, int withdrawAmount) {
        super("Insufficient Balance " + balance +
              " for withdrawal of " + withdrawAmount);
    }
}
class ATM{
    int amount ;
    public ATM(int amount){
        this.amount = amount;
    }
    public int getBalance(){
        return amount;
    }
    public void withdrawal(int withdrawAmount)
            throws InsufficientBalanceException {

        if (withdrawAmount > amount) {
            throw new InsufficientBalanceException(amount, withdrawAmount);
        }
        amount -= withdrawAmount;
    }
}
public class Program31{
    public static void main(String[] args){
        ATM a = new ATM(1000);
        System.out.println(a.getBalance());
        try {
            a.withdrawal(1500);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(a.getBalance());
    }
}