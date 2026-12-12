abstract class EnergySource {
   abstract double calculateEnergy(double powerKW, double hours);
}

class Solar extends EnergySource {
   double calculateEnergy(double powerKW, double hours) {
      return powerKW * hours;
   }
}

class Wind extends EnergySource {
   double calculateEnergy(double powerKW, double hours) {
      return powerKW * hours;
   }
}

public class Lab03_Solar_Energy {
   public static void main(String[] args) {
      System.out.println("Name: Aman Sudhakar");
      System.out.println("USN: 1WN25CS032");
      System.out.println("\nEnergy generated using dynamic dispatch:");
   
      EnergySource source = new Solar();
      double solarEnergy = source.calculateEnergy(5.0, 6.0);
      System.out.println("Solar energy generated: " + solarEnergy + " kWh");
   
      source = new Wind();
      double windEnergy = source.calculateEnergy(10.0, 4.0);
      System.out.println("Wind energy generated: " + windEnergy + " kWh");
   }
}
