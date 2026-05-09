package javaad;

import java.util.HashSet;
import java.util.Scanner;

public class HashSet16 {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
        HashSet<Character> set = new HashSet<>();
        
        System.out.println("Enter String: ");
        String a=sc.nextLine();
        
        for (int i = 0; i < a.length(); i++) {
        	set.add(a.toLowerCase().charAt(i));
        }
        
        if(a.length()==set.size()) {
        	System.out.println("Doesnt has duplicate characters");
        }
        else if(a.length()!=set.size()) {
        	System.out.println("Does has duplicate characters");
        }
	}

}
