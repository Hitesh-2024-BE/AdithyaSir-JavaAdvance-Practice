package javaad;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class c2 {

	public static void main(String[] args) {
		ArrayList <String> a = new ArrayList <>(); 
		 Scanner sc= new Scanner(System.in);
		for(int i=1;i<=5;i++) {
			System.out.println("Enter name: ");
			String b= sc.nextLine();
			a.add(b);
		}
		System.out.println(a.toString());
		
		Iterator<String> it = a.iterator();

		while(it.hasNext()) {
		    String v = it.next();
		    if(v.length() < 5) {
		        it.remove();  
		    }
		}
		System.out.println(a.toString());
	

}
}
