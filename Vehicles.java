
/**
 * Write a description of class Vehicles here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Vehicles
{
  protected int vehiclesID;
  protected String brand;
  protected double basePrice;
  
  public Vehicles(int vehiclesID, String brand, double basePrice)
  {
      this.vehiclesID=vehiclesID;
      this.brand=brand;
      this.basePrice=basePrice;
  }
  
  public double calcTax()
  {
      double calcTax=0.10 * basePrice;
      return calcTax;
  }
  
  public void displayVehiclesInfo()
  {
      System.out.println("vehiclesID = "+vehiclesID);
      System.out.println("brandname = "+brand);
      System.out.println("base price = "+basePrice);
  }
}
