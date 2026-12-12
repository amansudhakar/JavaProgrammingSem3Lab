class Book {
   private String title, author;
   private double price;
   static int count;
   Book(String t, String a, double p) { title = t; author = a; price = p; count++; }
   boolean search(String key) { 
      return title.equalsIgnoreCase(key); }
   boolean search(String t, String a) { 
      return title.equalsIgnoreCase(t) && author.equalsIgnoreCase(a); }
   void display() { System.out.println(title + " | " + author + " | Rs." + price); }
}

public class Lab02_Book {
   public static void main(String[] args) {
      System.out.println("Name: Aman Sudhakar\nUSN: 1WN25CS032");
      Book b1 = new Book("Java Programming", "James Gosling", 650);
      Book b2 = new Book("Data Structures", "Seymour Lipschutz", 540);
      System.out.println("\nBooks:");
      b1.display(); b2.display();
      System.out.println("Search by title: " + b1.search("Java Programming"));
      System.out.println("Search by title and author: " + b2.search("Data Structures", "Seymour Lipschutz"));
      System.out.println("Costlier book: " + (650 > 540 ? "Java Programming" : "Data Structures"));
      System.out.println("Book count: " + Book.count);
   }
}