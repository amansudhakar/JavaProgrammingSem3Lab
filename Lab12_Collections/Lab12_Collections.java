import java.util.*;
public class Lab12_Collections {
   public static void main(String[] args) {
      System.out.println("Name: Aman Sudhakar\nUSN: 1WN25CS032");
      LinkedList<String> route = new LinkedList<>();
      route.add("Bengaluru"); route.add("Mysuru"); route.add("Coorg");
      System.out.println("\nBus route using LinkedList: " + route);
      ArrayList<String> students = new ArrayList<>();
      students.add("Ramkrishna"); students.add("ANU");
      HashMap<String, String> placement = new HashMap<>();
      placement.put("Ramkrishna", "Software Engineer");
      placement.put("ANU", "Data Analyst");
      
      System.out.println("Students using ArrayList: " + students);
      System.out.println("Placement using HashMap: " + placement);
   }
}