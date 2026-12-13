package DAY5;
//Write a program to convert a String into an integer and handle NumberFormatException.
public class NumberFormatEx {
    public static void main(String[] args) {
       String str = "123";
        try {
            int num = Integer.parseInt(str);
            System.out.println("Converted number: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format!");
        }
    }
}
