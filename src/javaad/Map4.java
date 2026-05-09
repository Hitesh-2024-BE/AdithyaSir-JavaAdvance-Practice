package javaad;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Map4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        HashMap< String,Integer> line = new HashMap<>();

        System.out.println("Enter line: ");
        String a=sc.nextLine();
        String []arr=a.toLowerCase().split("\\s+");
        for(int i=0;i<arr.length;i++) {
        	line.put( arr[i],i);
        }
        for (Map.Entry< String,Integer> e : line.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        	}
        }
	}


