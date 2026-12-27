// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 2: Inheritance (Transport Fares)
public class Taxi extends Vehicle {

    private boolean airConditioned;

    // Constructor
    public Taxi(String reg, double baseFare, boolean airConditioned) {

        super(reg, 4, baseFare);

        this.airConditioned = airConditioned;
    }

    // Override calculateFare()
    @Override
    public double calculateFare(double km) {

        double fare = super.calculateFare(km);

        if (airConditioned) {
            fare = fare * 1.20;
        }

        return fare;
    }

    // Override getDetails()
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}