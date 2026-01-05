
/**
 * Write a description of class Staff here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Staff extends Person
{
    private int workingHours;
    private double ratePerHour;
    
    public Staff(int id, String name, int workingHours, double ratePerHour) 
    {
        super(id, name, 0); // monthlySalary not needed
        this.workingHours = workingHours;
        this.ratePerHour = ratePerHour;
    }
    
    public double calcSalary()
    {
        return workingHours * ratePerHour;
    }
}
