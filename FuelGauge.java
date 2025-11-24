
/**
 * Tracks fuel level in gallons
 *
 * @author Gabby Orio gorio@student.sdccd.edu
 * @version 11/23/25
 */
public class FuelGauge
{
    // instance variables - replace the example below with your own
    public static final int MAX_FUEL = 15;
    private int fuelAmount;

    /**
     * Creates a FuelGauge object with a given starting fuel
     * 
     * @param fuelAmount initial fuel as an int (in gallons)
     */
    public FuelGauge(int fuelAmount)
    {
        if (fuelAmount < 0) {
            this.fuelAmount = 0;
        } else if (fuelAmount > MAX_FUEL) {
            this.fuelAmount = MAX_FUEL;
        } else {
            this.fuelAmount = fuelAmount;
        }
    }

    /**
     * Copies a FuelGauge object
     *
     * @param other the fuelGauge object to copy
     */
    public FuelGauge(FuelGauge other) {
        this.fuelAmount = other.fuelAmount;
    }
    
    /**
     * Increments fuel by 1 gallon (up to MAX_FUEL)
     */
    public void incrementFuel()
    {
        if (fuelAmount < MAX_FUEL) {
            fuelAmount++;
        }
    }
    
    /**
     * Decrements fuel by 1 gallon (down to 0)
     */
    public void decrementFuel()
    {
        if (fuelAmount > 0) {
            fuelAmount--;
        }
    }
    
    /**
     * Returns current fuel level
     *
     * @return fuel amount (in gallons)
     */
    public int getFuelAmount() {
        return fuelAmount;
    }
}