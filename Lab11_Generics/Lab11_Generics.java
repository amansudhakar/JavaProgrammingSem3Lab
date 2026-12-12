class Patient<T> {
   private String name;
   private T record;
   Patient(String n, T r) { name = n; record = r; }
   void display() { System.out.println(name + " -> " + record); }
}
public class Lab11_Generics {
   public static void main(String[] args) {
      System.out.println("Name: Aman Sudhakar\nUSN: 1WN25CS032");
      System.out.println("\nGeneric patient records:");
      new Patient<Integer>("Sindhu", 101).display();
      new Patient<String>("ANU", "Blood group O+").display();
   }
}