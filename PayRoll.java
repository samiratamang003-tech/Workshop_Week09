
/**
 * Write a description of class PayRoll here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PayRoll
{
    public static void main(String[] args)
    {
        PermanentEmployee PE1 = new PermanentEmployee(111, "Samira", 30000, 5000, 3000);
        ContractEmployee CE1 = new ContractEmployee(222, "Aayun", 1000, 22);
        System.out.println("----- Permanent Employee -----");
        PE1.displayEmployees();
        System.out.println("Total Salary: " + PE1.calcTotalSalary());

        System.out.println("\n----- Contract Employee -----");
        CE1.displayEmployees();
        System.out.println("Total Salary: " + CE1.calcTotalSalary());
    }
}