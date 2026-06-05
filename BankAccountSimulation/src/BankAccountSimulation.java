import java.util.Scanner;

public class BankAccountSimulation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SavingsAccount acc = new SavingsAccount(1000);

        while (true) {

            System.out.println("\n===== BANK ACCOUNT MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Amount: ");
                    double depositAmount = sc.nextDouble();
                    acc.deposit(depositAmount);
                    System.out.println("Amount Deposited Successfully!");
                    break;

                case 2:
                    System.out.print("Enter Amount: ");
                    double withdrawAmount = sc.nextDouble();
                    acc.withdraw(withdrawAmount);
                    break;

                case 3:
                    acc.showBalance();
                    break;

                case 4:
                    System.out.println("\nTransaction History:");
                    acc.showHistory();
                    break;

                case 5:
                    System.out.println("Thank You For Using Our Bank!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}