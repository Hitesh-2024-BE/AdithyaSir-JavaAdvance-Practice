package javaad;
import java.util.Hashtable;
import java.util.Map;

public class Map3 {
    public static void main(String[] args) {
    
        Hashtable<Integer, String> table = new Hashtable<>();

        table.put(1, "Apple");
        table.put(2, "Banana");
        table.put(3, "Cherry");

        String oldValue = table.put(2, "Blueberry");

        System.out.println("Old value for key 2: " + oldValue);
        System.out.println("Current Hashtable entries:");

        for (Map.Entry<Integer, String> e : table.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}
