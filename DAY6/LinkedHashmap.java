package DAY6;
import java.util.*;
//Insertion order preserved
public class LinkedHashmap {
    public static void main(String args[]){
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();
        
        map.put(1, "Apple");
        map.put(4, "Banana");
        map.put(3, "Orange");
        map.put(2, "Mango");

        System.out.println("Linked HashMap: " + map);

    }
}
