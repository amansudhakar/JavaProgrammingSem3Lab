enum Result { PASS, FAIL }
public class Lab10_Enum_Autoboxing {
   public static void main(String[] args) {
      System.out.println("Name: Aman Sudhakar\nUSN: 1WN25CS032");
      int marks = 86;
      Integer boxedMarks = marks;
      int unboxedMarks = boxedMarks;
      Result result = unboxedMarks >= 40 ? Result.PASS : Result.FAIL;
      System.out.println("\nMarks: " + unboxedMarks);
      System.out.println("Result: " + result);
   }
}