package DAY6;
import java.util.*;
public class LinkedLists {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        for (String name: names) {
        System.out.println(name);
        }

        names.addFirst("Eve");
        names.addLast("Frank");
        for (String name: names){
        System.out.println(name);
        }

        names.removeFirst();
        names.removeLast();
        for (String name: names){
        System.out.println(name);
        }

        System.out.println("Size of the list : " + names.size());
  
        names.remove("Bob");
        for (String name: names){
        System.out.println(name);
        }

        LinkedList<Integer> numbers = new LinkedList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);

        for (Integer no: numbers) {
         System.out.println(no);
        }

        numbers.addFirst(0);
        numbers.addLast(5);
        for (Integer no: numbers) {
         System.out.println(no);
        }

    }
}
