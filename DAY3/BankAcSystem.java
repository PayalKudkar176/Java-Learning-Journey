package DAY3;

import java.math.BigDecimal;

// Parent Class
class BankAccount {

    protected String accountHolderName;
    protected BigDecimal balance;

    public BankAccount(String name, BigDecimal balance) {
        this.accountHolderName = name;
        this.balance = balance;
    }

    public void deposit(BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }

        balance = balance.add(amount);
        System.out.println("Amount deposited successfully");
    }

    public void withdraw(BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Invalid withdrawal amount");
            return;
        }

        if (amount.compareTo(balance) > 0) {
            System.out.println("Insufficient balance");
            return;
        }

        balance = balance.subtract(amount);
        System.out.println("Money withdrawn successfully");
    }

    public void displayBalance() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Current Balance: " + balance);
    }

    public void setAccountHolderName(String name) {
        accountHolderName = name;
        System.out.println("Name changed successfully");
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }
}

// Current Account Class
class CurrentAccount extends BankAccount {

    private final BigDecimal MAX_WITHDRAW_LIMIT =
            new BigDecimal("10000");

    public CurrentAccount(String name, BigDecimal balance) {
        super(name, balance);
    }

    @Override
    public void withdraw(BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Invalid amount");
        }
        else if (amount.compareTo(MAX_WITHDRAW_LIMIT) > 0) {
            System.out.println("Amount exceeds maximum withdrawal limit");
        }
        else {
            super.withdraw(amount);
        }
    }
}

// Saving Account Class
class SavingAccount extends BankAccount {

    private final BigDecimal MAX_WITHDRAW_LIMIT =
            new BigDecimal("1000");

    public SavingAccount(String name, BigDecimal balance) {
        super(name, balance);
    }

    @Override
    public void withdraw(BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Invalid amount");
        }
        else if (amount.compareTo(MAX_WITHDRAW_LIMIT) > 0) {
            System.out.println("Amount exceeds maximum withdrawal limit");
        }
        else {
            super.withdraw(amount);
        }
    }
}

// Main Class
public class BankAcSystem {

    public static void main(String[] args) {

        // Creating Current Account
        CurrentAccount current = new CurrentAccount(
                "Rahul",
                new BigDecimal("20000")
        );

        System.out.println("===== CURRENT ACCOUNT =====");

        current.displayBalance();

        current.deposit(new BigDecimal("5000"));

        current.withdraw(new BigDecimal("3000"));

        current.withdraw(new BigDecimal("15000"));

        current.displayBalance();


        // Creating Saving Account
        SavingAccount saving = new SavingAccount(
                "Amit",
                new BigDecimal("5000")
        );

        System.out.println("\n===== SAVING ACCOUNT =====");

        saving.displayBalance();

        saving.deposit(new BigDecimal("2000"));

        saving.withdraw(new BigDecimal("500"));

        saving.withdraw(new BigDecimal("2000"));

        saving.displayBalance();
    }
}
