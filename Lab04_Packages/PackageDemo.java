import transaction.Transaction;
import reports.Report;
public class PackageDemo {
   public static void main(String[] args) {
      System.out.println("Name: Aman Sudhakar\nUSN: 1WN25CS032");
      double total = Transaction.total(1000, 18);
      Report.show(total);
   }
}