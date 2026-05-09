package javaad;
import java.util.Scanner;

class Bank {
 public double rateOfInterest() {
     return 0.0; 
 }
}

class SBI extends Bank {
 @Override
 public double rateOfInterest() {
     return 8.5; 
 }
}

class ICICI extends Bank {
 @Override
 public double rateOfInterest() {
     return 7.0; 
 }
}

class HDFC extends Bank {
 @Override
 public double rateOfInterest() {
     return 7.5; 
 }
}

public class b7{
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     while(true) {
     System.out.println("Choose a bank to check the rate of interest:");
     System.out.println("1. SBI");
     System.out.println("2. ICICI");
     System.out.println("3. HDFC");
     System.out.println("4. Exit");
     System.out.print("Enter your choice (1-4): ");

     int choice = sc.nextInt();
     Bank bank; 

     switch (choice) {
         case 1: 
             bank = new SBI();
             break;
         case 2:
             bank = new ICICI();
             break;
         case 3:
             bank = new HDFC(); 
             break;
         case 4:
        	 System.out.println("Prg exited successfully");
        	 System.exit(0);
         default:
             System.out.println("Invalid choice. Displaying default rate of interest.");
             bank = new Bank(); 
             break;
     }

    
     System.out.println("Rate of Interest: " + bank.rateOfInterest() + "%");
 }
 }
}
