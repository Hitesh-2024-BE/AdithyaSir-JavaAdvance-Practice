package javaad;

import java.util.*;

public class d6 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		LinkedList <Integer> c = new LinkedList <>();
		for(int i=1;i<=5;i++) {
			int a=sc.nextInt();
			c.add(0,a);
		}
		System.out.println(c);
		c.remove();
		System.out.println(c);
	}

}
