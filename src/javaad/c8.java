package javaad;
//Count how many times a given element appears in an ArrayList.


import java.util.ArrayList;
import java.util.Scanner;

public class c8 {

	public static void main(String[] args) {
		ArrayList <Integer> c = new ArrayList <>(); 
		 
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<=6;i++) {
			System.out.println("enter number:");
			int d= sc.nextInt();
			c.add(d);
		}
		//1
		/*
		int []a= new int[c.size()]; //Array stores 0 
		System.out.println(a[1]);
		 for(int i = 0; i < c.size(); i++) { 
				for(int j= i;j<c.size()-1;j++) {
					if(c.get(i).equals(c.get(j+1))) {
						//a[i]++;
						int b=a[i];
						 b++;
						 a[i]=b;	
				}
				}
			}
		 System.out.println(a[1]);
		 for(int i = 0; i < c.size(); i++) { 
			 System.out.println(c.get(i)+ "is repeating"+a[i]+"times");
		 }
		 */
		 //2
		   int []a= new int[c.size()]; //Array stores 0 
		System.out.println(a[1]);
		 for(int i = 0; i < c.size(); i++) { 
			 int count=0;
				for(int j= 0;j<c.size()-1;j++) {
					if(c.get(i).equals(c.get(j+1))) {
					count++;	
				}
				}
				a[i]=count;
			}
		 
		 System.out.println(a[1]);
		 for(int i = 0; i < c.size(); i++) { 
			 System.out.println(c.get(i)+ "is repeating"+a[i]+"times");
		 }
		 
		 //3 
		/* System.out.print("Enter element to count: ");
	        int target = sc.nextInt();

	        int count = 0;

	        // Counting occurrences
	        for (int value : c) {
	        	
	            if (value == target) {
	                count++;
	            }
	        }

	        System.out.println("Element " + target + " appears " + count + " times.");
	
		System.out.println(c.toString());*/
	}

}
