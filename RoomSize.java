
/**
 * The RoomSize class represents a room with a name, length, and width.
 *
 * @author Gabby Orio gorio@student.sdccd.edu
 * @version 11/18/25
 */
public class RoomSize
{
    private String name;
    private double length;
    private double width;

    /**
     * Creates a RoomSize with given dimensions
     *
     * @param inName  the room name
     * @param inLen   the room length
     * @param inWidth the room width
     */
    public RoomSize(String inName, double  inLen, double inWidth)
    {
        name = inName;
        length = inLen;
        width = inWidth;
    }
    
    /**
     * Copies a RoomSize object and its dimensions
     *
     * @param object2 the RoomSize object to copy
     */
    public RoomSize(RoomSize object2)
    {
        this.name = object2.name;
        this.length = object2.length;
        this.width = object2.width;
    }
    
    /**
     * Computes the area of the room.
     *
     * @return the area (length × width)
     */
    public double getArea()
    {
        return length * width;
    }
    
    /**
     * Returns a string representation of the room.
     *
     * @return room information as a String
     */
    public String toString()
    {
        return "\nRoom: " + name + "\nLength: " + length + "\nWidth: " +
                    width + "\n Area: " + getArea() + "\n";
    }
}