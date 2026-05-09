package javaad;

		import java.util.HashMap;
		import java.util.Map;
import java.util.Scanner;

		public class Map1{
		    public static void main(String[] args) {
		    	Scanner sc=new Scanner(System.in);
		        HashMap<Integer, String> students = new HashMap<>();

		        for(int i=0;i<4;i++) {
		        	System.out.println("Enter roll no. of student "+(i+1));
		        	int roll=sc.nextInt();
		        	sc.nextLine();
		        
		        	System.out.println("Enter name: ");
		        	String name=sc.nextLine();
		     
		        	students.put(roll,name);
		        }
		        
		        for (Map.Entry<Integer, String> entry : students.entrySet()) {
		            System.out.println("Roll No: " + entry.getKey()
		                               + ", Name: " + entry.getValue());
		        }
		    }
		}
