interface ParkingCharge {
   double calculateCharge(int hours);
}

class TwoWheeler implements ParkingCharge {
   public double calculateCharge(int hours) {
      return hours * 10;
   }
}

class FourWheeler implements ParkingCharge {
   public double calculateCharge(int hours) {
      return hours * 25;
   }
}

public class Lab03_Parking {
   public static void main(String[] args) {
      System.out.println("Name: Aman Sudhakar");
      System.out.println("USN: 1WN25CS032");
      System.out.println("\nRuntime polymorphism for parking:");
   
      ParkingCharge vehicle = new TwoWheeler();
      System.out.println("Two-wheeler charge for 3 hours: Rs." + vehicle.calculateCharge(3));
      vehicle = new FourWheeler();
      System.out.println("Four-wheeler charge for 3 hours: Rs." + vehicle.calculateCharge(3));
   }
}
