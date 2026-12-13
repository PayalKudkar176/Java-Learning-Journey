package DAY1;

public class ArithmeticDemo {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;

        System.out.println("Addition: " + (a + b));       // 13
        System.out.println("Subtraction: " + (a - b));    // 7
        System.out.println("Multiplication: " + (a * b)); // 30
        System.out.println("Division: " + (a / b));       // 3
        System.out.println("Modulus: " + (a % b));        // 1

        // Increment and Decrement
        a++; // a becomes 11
        b--; // b becomes 2
        System.out.println("Incremented a: " + a);        // 11
        System.out.println("Decremented b: " + b);        // 2
    }
}

