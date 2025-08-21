package homeTasks;
//4. Class with Behavior
public class BankAccount_4 {
    private String accountNumber;
    private String holderName;
    private double balance;

    public void deposit(double amount) {
        if(amount < 0) System.out.println("The amount cannot be negative.");
        else balance += amount;
    }

    public void withdraw(double amount) {
        if(amount > balance && amount <0 )  System.out.println("not enough balance or unsuccessful entry");
        else balance -= amount;
    }

    public void displayBalance() {
        System.out.println("Balans is "+ balance);
    }

}
