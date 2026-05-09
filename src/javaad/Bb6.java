package javaad;

import java.util.Scanner;

public class Bb6 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter");
		int a=sc.nextInt();
		for(int i=a;i>=0;i--) {
			for(int k=0;k>=a;k++) {
				for(int j=a;j>=0;j-- ) {
					System.out.print("*");
				}
				System.out.println("");
			}
			System.out.println();
		}
	}
}
