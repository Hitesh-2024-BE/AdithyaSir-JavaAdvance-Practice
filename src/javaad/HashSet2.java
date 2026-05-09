package javaad;
import java.util.HashSet;
import java.util.Scanner;

public class HashSet2 {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
        HashSet<Integer> numbers = new HashSet<>();

        for (int i = 0; i < 5; i++) {
        	System.out.println("Enter number: ");
            int n = sc.nextInt();   
            numbers.add(n);             
        }
        
        System.out.println("Enter number To Check: ");
        int nc = sc.nextInt();  
       
        boolean a=true;
        for(int v:numbers) {
        	if(nc==v) {
        		System.out.println(nc+" exists");
        		a=false;
        		break;	
        	}
        }
     if(a) {
    	 System.out.println(nc+" doesn't exists");
     }
    }
}
