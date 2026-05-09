package javaad;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Map2 {
    public static void main(String[] args) {

    	Scanner sc=new Scanner(System.in);
        TreeMap<String, Integer> fruits = new TreeMap<>();

        for(int i=0;i<4;i++) {
        	System.out.println("Enter no. of fruit "+(i+1));
        	int n=sc.nextInt();
        	sc.nextLine();
        	System.out.println("Enter name: ");
        	String f=sc.nextLine();
        	 fruits.put(f,n);
        }

        for (Map.Entry<String, Integer> entry : fruits.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
