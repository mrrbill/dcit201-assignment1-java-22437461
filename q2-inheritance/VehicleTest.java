// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 2: Inheritance (Transport Fares)
public class VehicleTest {

    public static void main(String[] args) {

        // Create an array of Vehicle objects
        Vehicle[] vehicles = {

            new Trotro("GR-1234-24", 15, 5.00,
                    "Circle to Madina"),

            new Taxi("GR-5678-24", 10.00, true),

            new IntercityBus("GR-9012-24", 45, 20.00,
                    "STC"),

            new VipBus("GR-3456-24", 30, 30.00,
                    "VIP Jeoun", true)
        };

        // Display details and fare for each vehicle
        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf(
                "Fare for 20 km: GHS %.2f%n",
                vehicle.calculateFare(20)
            );

            System.out.println("--------------------------------");
        }
    }
}
