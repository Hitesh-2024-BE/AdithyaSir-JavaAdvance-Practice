package javaad;


import java.util.HashSet;

public class Bb3 {
	 public static void main(String[] args) {
	HashSet<Integer> et = new HashSet<>();
    et.add(10);
    et.add(5);
    et.add(20);
    et.add(1);
    et.add(15);

    if (et.isEmpty()) {
        System.out.println("The set is empty.");
        return;
    }

    int maxVal = Integer.MIN_VALUE;
    int minVal = Integer.MAX_VALUE;

    for (int val : et) {
        if (val > maxVal) {
            maxVal = val;
        }
        if (val < minVal) {
            minVal = val;
        }
    }

    System.out.println("Largest number: " + maxVal);
    System.out.println("Smallest number: " + minVal);
}
}
