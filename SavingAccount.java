
/**
 * Write a description of class SavingAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SavingAccount extends BankAccount
{
   private double interestRate;
   
   public SavingAccount(int accNum, String accHolderName, double balance, double interestRate)
   {
        super(accNum, accHolderName, balance);
        this.interestRate = interestRate;
    }
    
   public double calculateInterest()
   {
        return super.getBalance() * interestRate / 100;
   } 
}