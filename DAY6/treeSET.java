package DAY6;
//A TreeSet is a collection that stores unique elements in sorted order.
import java.util.TreeSet;

public class treeSET {
    public static void main(String[] args) {
    TreeSet<Integer> numbers = new TreeSet<>();
    numbers.add(40);
    numbers.add(10);
    numbers.add(30);
    numbers.add(20);

    for (int n : numbers) {
      System.out.println(n);
    }
  }
}


