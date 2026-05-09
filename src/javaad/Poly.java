package javaad;

import java.util.Scanner;

class Calc{
	Calc(){
		
	}
	
	public void add(int a,int b) {
		System.out.println(a+b);
	}
	
	public void add(int a,int b,int c1) {
		System.out.println(a+b+c1);
	}
	public void add(String a,String b) {
		System.out.println(a+b);
	}
}
class Calc1 extends Calc{
	Calc(){
		
	}
}
public class Poly {
	public static void main(String[] args){
		Calc obj = new Calc();
		obj.add(1, 2);
		obj.add("asd","pqr" );
		
		
		
		Scanner sc = new Scanner();
	}
}
