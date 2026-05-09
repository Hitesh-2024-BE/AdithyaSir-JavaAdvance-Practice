package javaad;

		import java.lang.reflect.Array;
import java.util.HashSet;
		import java.util.Scanner;

		public class HashSet6 {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        HashSet<String> cities = new HashSet<>();

		        System.out.println("Enter a sentence: ");
		        String sen = sc.nextLine();  

		        String []arr=sen.split("\\s+");
		        
		        for (int i = 0; i < arr.length; i++) {  
		        	cities.add(arr[i].toLowerCase());
		         }
		       
		        System.out.println("Number of Unique words are: "+cities.size());
		        System.out.println("HashSet of cities: " + cities);
		        
		        /*
		        public static void main(String[] args) {
		            Scanner sc = new Scanner(System.in);
		            HashSet<String> set = new HashSet<>();

		            System.out.println("Enter a sentence:");
		            String line = sc.nextLine();          // read full line

		            Scanner wordScanner = new Scanner(line); // second scanner over the line
		            while (wordScanner.hasNext()) {          // no String[] used
		                String w = wordScanner.next();
		                set.add(w.toLowerCase());            // optional: ignore case
		            }

		            System.out.println("Number of unique words = " + set.size());
		        
		    }
		             */
		    }

}
