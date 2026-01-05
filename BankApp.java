
/**
 * Write a description of class BankApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankApp
{
   public static void main (String[]args)
   {
       SavingAccount SA1 = new SavingAccount(111, "Samira", 10000, 5);
       CurrentAccount CA1 = new CurrentAccount(201, "Nima", 5000, 3000);
       
       System.out.println("----- Savings Account -----");
       SA1.deposit(2000);
       System.out.println("Interest: " + SA1.calculateInterest());
       System.out.println("Current Balance: " + SA1.getBalance());

       System.out.println("\n----- Current Account -----");
       CA1.deposit(1000);
       CA1.withdraw(7000);
       System.out.println("Current Balance: " + CA1.getBalance());
   }
}
