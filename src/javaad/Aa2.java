package javaad;

import java.util.Scanner;

class Book1 {
    private String title;
    private int pages;

    public Book1(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    public String getTitle() {
        return title;
    }

    public int getPages() {
        return pages;
    }

    public void printDetails() {
        System.out.println("Title: " + this.title);
        System.out.println("Pages: " + this.pages);
    }
}
    public class Aa2{
    public static void main(String[] args) {
        
    	 Scanner sc=new Scanner(System.in);
    	 
    	 System.out.print("Enter title: ");
         String a = sc.nextLine();
         
         System.out.print("Enter page no: ");
         int page_no = sc.nextInt();
         
        Book1 myBook = new Book1(a,page_no);

        myBook.printDetails();
    }
}