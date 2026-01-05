
/**
 * Write a description of class VehiclesApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VehiclesApp
{
    public static void main (String[]args)
    {
        Cars c1=new Cars(111, "porsche", 90000, 4, "diesel");
        
        bike b1=new bike(222, "TVS", 50000, 999);
        
        System.out.println("----- Car Details -----");
        c1.displayVehiclesInfo();
        System.out.println("Tax: " + c1.calcTax());
        System.out.println("Final Price: " + c1.calcFinalPrice());

        System.out.println("\n----- Bike Details -----");
        b1.displayVehiclesInfo();
        System.out.println("Tax: " + b1.calcTax());
        System.out.println("Final Price: " + b1.calcFinalPrice());
    }
}
