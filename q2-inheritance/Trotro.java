// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 2: Inheritance (Transport Fares)
public class Trotro extends Vehicle {

    private String route;

    // Constructor
    public Trotro(String reg, int capacity, double baseFare, String route) {

        super(reg, capacity, baseFare);

        this.route = route;
    }

    // Override calculateFare()
    @Override
    public double calculateFare(double km) {

        return baseFare + 0.80 * km;
    }

    // Override getDetails()
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Route: " + route;
    }
}