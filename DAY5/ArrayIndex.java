package DAY5;
// Write a program to handle ArrayIndexOutOfBoundsException.

public class ArrayIndex {
    public static void main(String args[]) {
        int arr[] = {1, 2, 3, 4, 5};
        try {
            System.out.println(arr[10]); 
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds!");
        }
    }
}
