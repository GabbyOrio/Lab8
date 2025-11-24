import java.util.Scanner;
/**
 * Demo application that reads room data from the user and displays 
 * carpet cost for two rooms
 *
 * @author Gabby Orio gorio@student.sdccd.edu
 * @version 11/18/25
 */
public class CarpetCostDemo
{
    /**
     * Runs the CarpetCost demo.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        //  masterRoom
        System.out.print("Enter room name: ");
        String name = keyboard.nextLine();
        System.out.print("Enter room length: ");
        double length = keyboard.nextDouble();
        System.out.print("Enter room width: ");
        double width = keyboard.nextDouble();
        System.out.print("Enter cost per square foot: ");
        double cost = keyboard.nextDouble();
        
        RoomSize temp = new RoomSize(name, length, width);
        CarpetCost masterRoom = new CarpetCost(temp, cost);
        System.out.println(masterRoom);
        System.out.println();
        
        String clearOut = keyboard.nextLine();
        
        // livingRoom
        System.out.print("Enter room name: ");
        name = keyboard.nextLine();
        System.out.print("Enter room length: ");
        length = keyboard.nextDouble();
        System.out.print("Enter room width: ");
        width = keyboard.nextDouble();
        System.out.print("Enter cost per square foot: ");
        cost = keyboard.nextDouble();
        
        CarpetCost livingRoom = new CarpetCost(new RoomSize(name, length, width), 
                                    cost);
        System.out.println(livingRoom);
        keyboard.close();
    }
}