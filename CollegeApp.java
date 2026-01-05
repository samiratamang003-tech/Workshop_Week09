
/**
 * Write a description of class CollegeApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CollegeApp
{
   public static void main (String[]args)
   {
       Teacher T1 = new Teacher(1, "Samira", 40000, "Java", 20000);
       Staff S1 = new Staff(2, "Nima", 160, 200);
       
       System.out.println("Teacher Annual Salary: " + T1.calcAnnualSalary());
       System.out.println("Staff Salary: "  + S1.calcSalary());
       System.out.println("College Name: " + Person.collegeName);
   }
}