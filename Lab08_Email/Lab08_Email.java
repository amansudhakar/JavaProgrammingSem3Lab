public class Lab08_Email {
   public static void main(String[] args) {
      String email = "asudhakar@example.com";
      System.out.println("Name: Aman Sudhakar\nUSN: 1WN25CS032");
      System.out.println("\nEmail: " + email);
      System.out.println("Username: " + email.substring(0, email.indexOf('@')));
      System.out.println("Domain: " + email.substring(email.indexOf('@') + 1));
      System.out.println("Contains @: " + email.contains("@"));
      System.out.println("Lowercase: " + email.toLowerCase());
   }
}