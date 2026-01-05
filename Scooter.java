
/**
 * Write a description of class Scooter here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Scooter extends Vehicle
{
    private boolean hasGears;
    
    public Scooter(String brandName, int maxSpeed, boolean hasGears)
    {
        super(brandName, maxSpeed);
        this.hasGears=hasGears;
    }
    
    public void displayDetails()
    {
        System.out.println("Scooter brand name: "+ super.brandName);
        System.out.println("Scooter maximum speed: "+ super.maxSpeed);
        System.out.println("Gears for this Scooter: "+ this.hasGears);
    }
}
