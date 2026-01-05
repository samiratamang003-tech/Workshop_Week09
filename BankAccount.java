
/**
 * Write a description of class BankAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount
{
    protected int accNum;
    protected String accHolderName;
    protected double balance;
    
    public BankAccount(int accNum, String accHolderName, double balance)
    {
        this.accNum = accNum;
        this.accHolderName = accHolderName;
        this.balance = balance;
    }
    
    public void deposit(double amount) 
    {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
    
    public double getBalance() 
    {
        return balance;
    }
}