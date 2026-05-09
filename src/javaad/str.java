package javaad;

import java.util.Stack;

public class str {

	public static void main(String[] args) {
		
		        Stack<Integer> stack = new Stack<>();

		        // Check if stack is empty
		        if (stack.isEmpty()) {
		            System.out.println("Stack is empty.");
		        } else {
		            System.out.println("Stack is not empty.");
		        }

		        // Add an element
		        stack.push(10);

		        // Check again
		        if (stack.isEmpty()) {
		            System.out.println("Stack is empty.");
		        } else {
		            System.out.println("Stack is not empty.");
		        }
		  
	}

}
