// Create an interface account with methods Account_deposit(amount) and Account_withdraw(amount).
interface Account {
    void Account_deposit(double amount);
    void Account_withdraw(double amount);
}
class Account_Bank implements Account{
    private double balance;
    public Account_Bank(double initialBalance) {
        this.balance = initialBalance;
    }
    public double getBalance() {
        return balance;
    }
    public void setbalance(double balance) {
        this.balance = balance;
    }
    @Override
    public void Account_deposit(double amount){
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $ " + amount);
        } else {
            System.out.println("Invalid Deposit Amount!!!!!!");
        }
    }
    @Override
    public void Account_withdraw(double amount){
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $ " + amount);
        } else {
            System.out.println(" Insufficient Balance or Invalid Withdraw Amount!!!!!!");
        }
    }
}

class Account_Savings extends Account_Bank{
    public Account_Savings(double initialBalance) {
        super(initialBalance);
    }
    @Override
    public void Account_withdraw(double amount){
        if (amount > 0 && amount <= getBalance()) {
            setbalance(getBalance() - amount);
            System.out.println("Withdrawn from Savings: $ " + amount);
        } else {
            System.out.println(" Insufficient Balance or Invalid Withdraw Amount from Savings!!!!!!");
        }
    }
}
public class Main{
    public static void main(String[] args){
        Account_Savings savings = new Account_Savings(1000);
        System.out.println("Initial Savings Balance: $ " + savings.getBalance());
        savings.Account_deposit(500);
        savings.Account_withdraw(300);
        savings.Account_withdraw(1500); 
        System.out.println("Final Savings Balance: $ " + savings.getBalance()); 
    }
}
