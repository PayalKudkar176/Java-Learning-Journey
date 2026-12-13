package DAY3;
import java.util.Scanner;

// Parent Class
class BankAccount {
    private String accountHolderName;
    private String accountNumber;
    protected double balance;

    // Setter method to store private values
    public void setAccountDetails(String name, String accNo, double initialBalance) {
        accountHolderName = name;
        accountNumber = accNo;
        balance = initialBalance;
    }

    // Getter methods
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    // Deposit method
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
        showDetails();
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
        showDetails();
    }

    // Show account details and total balance
    public void showDetails() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Total Balance : " + balance);
        System.out.println("----------------------------");
    }
}

// Child Class 1: Savings Account
class SavingsAccount extends BankAccount {
    @Override
    public void withdraw(double amount) {
        if (balance - amount >= 500) { // Minimum balance of 500 required
            balance -= amount;
            System.out.println("Savings Withdrawn: " + amount);
        } else {
            System.out.println("Cannot withdraw! Minimum balance of 500 required.");
        }
        showDetails();
    }
}

// Child Class 2: Current Account
class CurrentAccount extends BankAccount {
    @Override
    public void withdraw(double amount) {
        if (balance - amount >= -2000) { // Allows 2000 overdraft
            balance -= amount;
            System.out.println("Current Withdrawn: " + amount);
        } else {
            System.out.println("Cannot withdraw! Overdraft limit exceeded.");
        }
        showDetails();
    }
}

// Main Class
public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select Account Type (1. Savings  2. Current): ");
        int type = sc.nextInt();
        sc.nextLine(); // Clear newline buffer

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double initialBalance = sc.nextDouble();

        // Parent reference holding Child object (Runtime Polymorphism)
        BankAccount account;
        if (type == 1) {
            account = new SavingsAccount();
        } else {
            account = new CurrentAccount();
        }

        account.setAccountDetails(name, accNo, initialBalance);

        // Simple Menu Loop
        while (true) {
            System.out.println("\n1. Deposit  2. Withdraw  3. Show Balance  4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter deposit amount: ");
                double amt = sc.nextDouble();
                account.deposit(amt);
            } else if (choice == 2) {
                System.out.print("Enter withdraw amount: ");
                double amt = sc.nextDouble();
                account.withdraw(amt);
            } else if (choice == 3) {
                account.showDetails();
            } else if (choice == 4) {
                System.out.println("Thank you for banking with us!");
                break;
            } else {
                System.out.println("Invalid option!");
            }
        }

        sc.close();
    }
}
