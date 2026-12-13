package DAY5;
//custom exception class
class AgeLimitException extends Exception {
    public AgeLimitException(String message) {
        super(message);
    }
}

public class CustomException {
    public static void main(String args[]) throws AgeLimitException {
        int age = 20;
        
        if (age < 18) {
            throw new AgeLimitException("Access denied - You must be at least 18 years old.");
        } else {
            System.out.println("Access granted - You are old enough!");
        }
    }
}
