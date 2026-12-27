// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 2: Inheritance (Transport Fares)
public class VipBus extends IntercityBus {

    private boolean hasWifi;

    // Constructor
    public VipBus(String reg, int capacity, double baseFare,
                  String company, boolean hasWifi) {

        super(reg, capacity, baseFare, company);

        this.hasWifi = hasWifi;
    }

    // Override calculateFare()
    @Override
    public double calculateFare(double km) {

        return super.calculateFare(km) * 1.5;
    }

    // Override getDetails()
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}