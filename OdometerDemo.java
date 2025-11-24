
/**
 * Driver application to test the Odometer and FuelGauge classes.
 * 
 * @author Gabby Orio gorio@student.sdccd.edu
 * @version 11/23/25
 */
public class OdometerDemo 
{
    public static void main(String[] args) {
        // case 1
        FuelGauge car1Gauge = new FuelGauge(6);
        System.out.println("Car1 gas level: " + car1Gauge.getFuelAmount());
        System.out.println("Car1 is filling up");

        while (car1Gauge.getFuelAmount() < FuelGauge.MAX_FUEL) {
            car1Gauge.incrementFuel();
        }
        System.out.println("Car1 gas level: " + car1Gauge.getFuelAmount());
        System.out.println("Car1 is off");
        System.out.println("------------------");

        Odometer car1Odometer = new Odometer(1000, car1Gauge);
        while (car1Odometer.getFuelLevel() > 0) {
            car1Odometer.incrementMileage();
            System.out.printf(
                "Mileage: %,d, Fuel(Gal Left): %d%n",
                car1Odometer.getMileage(),
                car1Odometer.getFuelLevel()
            );
        }
        System.out.println();
        System.out.println("==================");
        System.out.println();

        // case 2
        FuelGauge car2Gauge = new FuelGauge(8);
        System.out.println("Car2 gas level: " + car2Gauge.getFuelAmount());
        System.out.println("Car2 is filling up");

        while (car2Gauge.getFuelAmount() < FuelGauge.MAX_FUEL) {
            car2Gauge.incrementFuel();
        }
        System.out.println("Car2 gas level: " + car2Gauge.getFuelAmount());
        System.out.println("Car2 is off");
        System.out.println("------------------");

        Odometer car2Odometer = new Odometer(999_850, car2Gauge);

        while (car2Odometer.getFuelLevel() > 0) {
            car2Odometer.incrementMileage();
            System.out.printf(
                "Mileage: %,d, Fuel(Gal Left): %d%n",
                car2Odometer.getMileage(),
                car2Odometer.getFuelLevel()
            );
        }
    }
}