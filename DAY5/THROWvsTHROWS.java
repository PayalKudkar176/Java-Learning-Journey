package DAY5;
//Write a program to demonstrate the difference between throw and throws.
public class THROWvsTHROWS {
    //throws declares that this method may generate an exception.
    static void checkAge(int age) throws ArithmeticException {
        if (age < 18) {
            throw new ArithmeticException("Access denied - You must be at least 18 years old.");
            //throw actually generates an exception.
        } else {
            System.out.println("Access granted - You are old enough!");
        }
    }
    public static void main(String[] args) {
        try {
            checkAge(15); 
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
