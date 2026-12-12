class BusReservation {
   private int seats = 2;
   synchronized void reserve(String passenger) {
      if (seats > 0) {
         System.out.println(passenger + " reserved seat " + seats--);
      } else {
         System.out.println(passenger + ": no seats available");
      }
   }
}
public class Lab09_Bus {
   public static void main(String[] args) throws InterruptedException {
      System.out.println("Name: Aman Sudhakar\nUSN: 1WN25CS032");
      BusReservation bus = new BusReservation();
      Thread t1 = new Thread(() -> bus.reserve("Aman"));
      Thread t2 = new Thread(() -> bus.reserve("ANU"));
      Thread t3 = new Thread(() -> bus.reserve("RAHUL"));
      t1.start(); t2.start(); t3.start();
      t1.join(); t2.join(); t3.join();
      System.out.println("Synchronization prevented double booking.");
   }
}