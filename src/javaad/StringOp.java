package javaad;

import java.util.ArrayList;

public class StringOp {
	public static void main(String[] args) {
		String a="ABCD",b="";
		ArrayList java;
		for(int i=a.length()-1;i>=0;i++) {
			b+=a.charAt(i);
		}
	}
}
