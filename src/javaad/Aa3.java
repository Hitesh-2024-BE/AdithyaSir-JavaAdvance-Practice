package javaad;
import java.util.Scanner;

public class Aa3 {
    String type;
    int year;

    public Aa3(String type, int year) {
        this.type = type;
        this.year = year;
        System.out.println("Vehicle constructor called. Type: " + type + ", Year: " + year);
    }

    public void Aa3() {
        System.out.println("Vehicle method called. This vehicle is " + type + " from " + year + ".");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Vehicle Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Vehicle Year: ");
        int year = sc.nextInt();

        System.out.println();
        Aa3 car = new Aa3(type, year);
        car.Aa3();

    }
}

