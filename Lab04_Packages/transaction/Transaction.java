package transaction;
public class Transaction {
   public static double total(double amount, double tax) { 
      return amount + amount * tax / 100; }
}