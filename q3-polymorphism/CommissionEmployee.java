// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 3: Polymorphism (Staff Payroll)
public class CommissionEmployee extends Employee {

    private double salesTotal;
    private double commissionRate;

    // Constructor
    public CommissionEmployee(String name, String staffId,
                              double baseSalary,
                              double salesTotal,
                              double commissionRate) {

        super(name, staffId, baseSalary);

        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    // Calculate commission pay
    @Override
    public double calculatePay() {

        return super.calculatePay()
                + (salesTotal * commissionRate);
    }

    // Return role
    @Override
    public String getRole() {
        return "Commission";
    }

    // Getter for sales
    public double getSalesTotal() {
        return salesTotal;
    }
}