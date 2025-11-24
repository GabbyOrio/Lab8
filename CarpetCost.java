
/**
 * The CarpetCose class computes total carpet cost for a given room size
 * and cost per square foot.
 *
 * @author Gabby Orio gorio@student.sdccd.edu
 * @version 11/18/25
 */
public class CarpetCost
{
    // instance variables - replace the example below with your own
    private RoomSize size;
    private double costPerSqFt;

    /**
     * Creates a CarpetCost object using a RoomSize and cost per sq ft
     *
     * @param area the RoomSize object
     * @param cost cost per square foot
     */
    public CarpetCost(RoomSize area, double cost)
    {
        // initialise instance variables
        this.size = new RoomSize(area);
        this.costPerSqFt = cost;
    }
    
    /**
     * Computes total carpet cost.
     *
     * @return total cost of carpet as a double
     */
    public double getCost()
    {
        return size.getArea() * costPerSqFt;
    }
    
    /**
     * Returns a string representation of the CarpetCost object
     *
     * @return CarpetCost information as a String
     */
    public String toString()
    {
        return size.toString() +  "Cost per sq ft = $" + 
                String.format("%.2f", costPerSqFt) +
               "\nTotal cost = $" + String.format("%,.2f", getCost());
    }

}