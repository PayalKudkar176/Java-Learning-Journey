package DAY1;
public class OperatorsDemo {
    public static void main(String[] args) {
        int age = 22;
        boolean hasTicket = true;

        // Using comparison (>=) and logical (&&) operators
        if (age >= 18 && hasTicket == true) {
            System.out.println("Entry allowed.");
        } else {
            System.out.println("Entry denied.");
        }

        // Using logical OR (||) and NOT EQUAL (!=)
        int day = 7; // 1 = Monday ... 7 = Sunday
        if (day == 6 || day == 7) {
            System.out.println("It is the weekend!");
        }
    }
}

