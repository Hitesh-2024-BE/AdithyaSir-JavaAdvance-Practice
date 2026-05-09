package javaad;
// it can take more than two words although hashset does store more than one null value
import java.util.HashSet;
import java.util.Scanner;

public class HashSet15 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        HashSet<Character> set = new HashSet<>();
        
        System.out.println("Enter String: ");
        String a=sc.nextLine();
       
        for (int i = 0; i < a.length(); i++) {
        	set.add(a.charAt(i));
        }
        System.out.println(set);
        char [] ch= {'a','e','i','o','u','A','E','I','O','U'};
        
        for (int i = 0; i < ch.length; i++) {
        			set.remove(ch[i]);
        }
        System.out.println(set);
        
        String reconstruct="";
        for (int i = 0; i < a.length(); i++) {
        	char s=a.charAt(i);
        	if(set.contains(s)) {
        		reconstruct=reconstruct+s;
        	}
        }
        System.out.println(reconstruct);
        
	}

}
