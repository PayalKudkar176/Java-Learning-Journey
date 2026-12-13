package DAY6;
import java.util.ArrayList;
public class ArrayLists {
 public static void main(String[] args) {
    ArrayList<String> name = new ArrayList<>();
        name.add("Apple");
        name.add("Banana");
        name.add("Orange");

    System.out.println("ArrayList: " + name);

    System.out.println(name.get(1));

    System.out.println(name.set(2,"Strawberry"));
    System.out.println("Updated list : " + name);

    System.out.println(name.remove("Apple"));
    System.out.println("Updated list : " + name);

    System.out.println("Size of the list : " + name.size());
  
    name.remove("Banana");
    System.out.println("Updated list : " + name);

    for (String fruit : name) {
        System.out.println(fruit);
    }
    
    System.out.println(name.isEmpty());

    name.clear();

    System.out.println(name.isEmpty());
  }
}
    