
package DAY5;
import java.util.Scanner;

class LoginException extends Exception {
    LoginException(String msg) {
        super(msg);
    }
}

class LoginSystem {
    public static void main(String args[]) {
        try (Scanner sc = new Scanner(System.in)) {

            String username, password;

            System.out.print("Enter Username: ");
            username = sc.nextLine();

            System.out.print("Enter Password: ");
            password = sc.nextLine();

            try {
                if (username.equals("admin") && password.equals("1234")) {
                    System.out.println("Login Successful!");
                } else {
                    throw new LoginException("Wrong Username or Password!");
                }
            }
            catch (LoginException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
