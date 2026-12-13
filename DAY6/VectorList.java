package DAY6;

import java.util.Vector;

public class VectorList {
    public static void main(String[] args) {
        Vector<String> fruits = new Vector<String>();

        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Banana");

        System.out.println("Fruits: " + fruits);

        System.out.println("First Fruit: " + fruits.get(0));

        fruits.remove("Mango");

        System.out.println("After Removing: " + fruits);
    }
}
