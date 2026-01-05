
/**
 * Write a description of class PermanentEmployee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PermanentEmployee extends Employees
{
    private double HRA;
    private double DA;
    
    public PermanentEmployee(int employeeId, String name, double basicSalary, double HRA, double DA)
    {
        super(employeeId, name, basicSalary);
        this.HRA = HRA;
        this.DA = DA;
    }
    
    public double calcTotalSalary() 
    {
        return basicSalary + HRA + DA + calcBonus();
    }
}