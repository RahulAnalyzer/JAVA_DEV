package Java_basic.Method;
public class BankAccount {
    String accountHolder;
    double balance;

    //method to deposit money
    void deposit(double amount){
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    // method to withdraw money
    void withdraw(double amount){
        if(amount > balance){
            System.out.println("Insufficient Balance");
        }else{
            balance = balance - amount;
            System.out.println("Withdrawn: " + balance);
        }


    }
    //method to check balance
    void checkBalance(){
        System.out.println("Current Balance: " + balance);
    }
    public static void main(String[] args){
        BankAccount acc = new BankAccount();
        acc.accountHolder = "Rahul Singh";
        acc.balance = 1000;

        acc.deposit(500);
        acc.withdraw(200);
        acc.checkBalance();
    }
}
