package DAY6;
//sets do not allow duplicate elements.
//does not maintain order
public class HASHset {
  public static void main(String[] args) {
    // Create a HashSet
    java.util.HashSet<String> set = new java.util.HashSet<>();

    // Add elements to the HashSet
        set.add("Apple");
        set.add("Banana");
        set.add("Orange");
        set.add("Mango");

    // Display the HashSet
        System.out.println("HashSet: " + set);

    // Check if an element exists in the HashSet
        System.out.println("Contains 'Banana': " + set.contains("Banana"));

    // Remove an element from the HashSet
        set.remove("Mango");
        System.out.println("After removing 'Mango': " + set);

    // Iterate through the HashSet
        System.out.println("Iterating through HashSet:");
        for (String fruit : set) {
            System.out.println(fruit);
        }
  }
}
