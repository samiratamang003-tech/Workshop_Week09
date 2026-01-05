
/**
 * Write a description of class Bike here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class bike extends Vehicles
{
    private int engineCapacity;
    
    public bike(int vehiclesID, String brand, double basePrice, int engineCapacity)
    {
        super(vehiclesID, brand, basePrice);
        this.engineCapacity=engineCapacity;
    }
    
    public double calcFinalPrice()
    {
        double tax = super.calcTax();
        return basePrice + tax;
    } 
}
