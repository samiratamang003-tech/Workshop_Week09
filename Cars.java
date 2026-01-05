
/**
 * Write a description of class Cars here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Cars extends Vehicles
{
    int doorNum;
    String fuelType;
    
    public Cars(int vehiclesID, String brand, double basePrice,  int doorNum, String fuelType)
    {
        super(vehiclesID, brand, basePrice);
        this.doorNum = doorNum;
        this.fuelType = fuelType;
    }
    
    public double calcFinalPrice() 
    {
        double tax = calcTax();
        double luxuryCharge = basePrice * 0.05;
        return basePrice + tax + luxuryCharge;
    }
}
