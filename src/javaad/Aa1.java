package javaad;
 class Book {
  
    String title;
    int pages;

    public Book() {
        title = "Unknown";
        pages = 0;
    }

    public void printDetails() {
        System.out.println("Title: " + title);
        System.out.println("Pages: " + pages);
    }
}
    public class Aa1{
    public static void main(String[] args) {
      
        Book myBook = new Book();

        System.out.println("Details of myBook:");
        myBook.printDetails();
    }
}
