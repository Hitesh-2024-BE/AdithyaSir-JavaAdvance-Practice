package javaad;

import java.util.Scanner;
import java.util.Stack;

public class Vector3 {

	public static void main(String[] args) {
		
		Stack <Character> s= new Stack <>();
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter name : ");
		String a=sc.next();

		for(int i=0;i<=a.length()-1;i++) {
			s.push(a.charAt(i));
		}
		System.out.println(s.toString());
		
		String b="";
		for(int j=s.size();j>0;j--) {
			//System.out.print(s.peek());
			 b += s.peek();
			s.pop();
			
		}
		System.out.println(b);
	}

	
}
