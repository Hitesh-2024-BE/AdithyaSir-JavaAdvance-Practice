package javaad;
import java.util.LinkedList;

public class d2 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
      
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Date");
        
        System.out.println("Original: " + list);

        
        String first = list.removeFirst();  
        System.out.println("Removed first: " + first);

       
        String last = list.remove(list.size()-1);
        System.out.println("Removed last: " + last);
        
        System.out.println("After removals: " + list);
    }
}
