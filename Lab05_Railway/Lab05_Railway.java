class NoSeatsException extends Exception {
   NoSeatsException(String message) { super(message); }
}
public class Lab05_Railway {
   static int seats = 2;
   static void reserve(String passenger) throws NoSeatsException {
      if (seats == 0) throw new NoSeatsException("No seats available for " + passenger);
      System.out.println("Ticket reserved for " + passenger + " | Seat " + seats);
      seats--;
   }
   public static void main(String[] args) {
      System.out.println("Name: Aman Sudhakar\nUSN: 1WN25CS032");
      try { reserve("G PRASANNA"); reserve("ANU"); reserve("RAHUL"); }
      catch (NoSeatsException e) { System.out.println("Exception handled: " + e.getMessage()); }
   }
}