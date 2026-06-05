import java.util.ArrayList;

public class Account {

    protected double balance;
    protected ArrayList<String> history = new ArrayList<>();

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        history.add("Deposited: ₹" + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            history.add("Withdrawn: ₹" + amount);
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void showBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No Transactions Yet!");
        } else {
            for (String transaction : history) {
                System.out.println(transaction);
            }
        }
    }
}