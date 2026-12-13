package DAY5;
//3. Write a program using multiple catch blocks to handle different exceptions.
public class MultipleCatchBlock {
    public static void main(String args[]) {
        try {
            int a = 10;
            int b = 2;
            int arr[] = {10, 20, 30};
            System.out.println("Division: " + (a / b));
            System.out.println(arr[5]);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index!");
        }
        catch (Exception e) {
            System.out.println("Some error occurred!");
        }
    }
}
