package javaad;

import java.util.Stack;

public class Vector5 {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();
 
        int i=0;
        for(int c : stack) {
        	System.out.println(c);
        	i++;
        }
        if(i==0){
        	 System.out.println("Stack is empty.");
        }
        else {
            System.out.println("Stack is not empty.");
        }
        
    }
}
