package DAY6;
import java.util.TreeMap;
public class TreeMAP {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(3, "Apple");
        map.put(1, "Banana");
        map.put(4, "Orange");
        map.put(2, "Mango");

        System.out.println("TreeMap: " + map);

        for(Integer key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }
    }
}
