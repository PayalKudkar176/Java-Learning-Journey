package DAY5;
//Create a custom exception "InsufficientBalanceException" for a Bank Account. 
//If the withdrawal amount exceeds the available balance, throw an exception.
import java.util.Scanner;

class LowBalanceError extends Exception {
    LowBalanceError(String message) {
        super(message);
    }
}
class MyBank {
    double money = 5000;
    void takeMoney(double withdraw) throws LowBalanceError {
        if (withdraw > money) {
            throw new LowBalanceError("Insufficient Balance!");
        }
        else {
            money = money - withdraw;
            System.out.println("Withdrawal Successful!");
            System.out.println("Remaining Balance: " + money);
        }
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        MyBank account = new MyBank();
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();
        try {
            account.takeMoney(amount);
        }
        catch (LowBalanceError e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}

