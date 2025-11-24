
/**
 * Represents an odometer that uses a FuelGauge
 *
 * @author Gabby Orio gorio@student.sdccd.edu
 * @version 11/23/25
 */
public class Odometer
{
    // instance variables - replace the example below with your own
    private static final int MAX_MILES = 999_999;
    private static final int MILES_PER_GALLON = 24;
    
    private int mileage;
    private int miles_since_adding_fuel;
    private FuelGauge gauge;
    
    /**
     * Creates an Odometer with given mileage and FuelGauge.
     *
     * @param mileage starting mileage
     * @param gauge   FuelGauge object
     */
    public Odometer(int mileage, FuelGauge gauge)
    {
        this.mileage = mileage;
        this.gauge = new FuelGauge(gauge);
        this.miles_since_adding_fuel = 0;
    }
    
    /**
     * Increments mileage by 1 mile and burns fuel for every 24 miles driven
     */
    public void incrementMileage() 
    {
        if (gauge.getFuelAmount() == 0) {
            return; // no fuel, car can't move
        }
        mileage++;
        if (mileage > MAX_MILES) {
            mileage = 0;
        }
        miles_since_adding_fuel++;
        if (miles_since_adding_fuel % MILES_PER_GALLON == 0) {
            gauge.decrementFuel();
        }
    }

    /**
     * Returns current mileage.
     *
     * @return mileage in miles
     */
    public int getMileage() 
    {
        return mileage;
    }  

    /**
     * Returns current fuel level from the internal gauge.
     *
     * @return fuel amount in gallons
     */
    public int getFuelLevel()
    {
        return gauge.getFuelAmount();
    }
}