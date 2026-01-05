
/**
 * Write a description of class Person here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Person
{
    protected int id;
    protected String name;
    protected double monthlySalary;
    protected static String collegeName = "Islington College";
    
    public Person(int id, String name, double monthlySalary) 
    {
        this.id = id;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    // Annual salary
    public double calcAnnualSalary()
    {
        return monthlySalary * 12;
    }
}