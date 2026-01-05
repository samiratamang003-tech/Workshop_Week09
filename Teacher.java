
/**
 * Write a description of class Teacher here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Teacher extends Person
{
    private String subject;
    private double bonus;
    
    public Teacher(int id, String name, double monthlySalary, String subject, double bonus) 
    {
        super(id, name, monthlySalary);
        this.subject = subject;
        this.bonus = bonus;
    }
    
     // Override annual salary
    @Override
    public double calcAnnualSalary()
    {
        return super.calcAnnualSalary() + bonus;
    }
}
