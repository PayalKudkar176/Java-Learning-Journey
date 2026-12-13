package DAY6;
//key value pair
//does not maintain order
//allows one null key and multiple null values
//key : unique, value : can be duplicate
import java.util.HashMap;
public class hashMAP {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        // Adding key-value pairs to the HashMap
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Orange");
        map.put(4, "Mango");

        System.out.println("HashMap: " + map);

        // Accessing a value using its key
        System.out.println("Value for key 2: " + map.get(2));

        // Checking if a key exists 
        System.out.println("Contains key 3: " + map.containsKey(3));

        // Removing a key-value pair 
        map.remove(4);
        System.out.println("After removing key 4: " + map);

        // Iterating 
        System.out.println("Iterating through HashMap:");
        for (Integer key : map.keySet()) {
            System.out.println( key + " : " + map.get(key));
        }
    }
}
