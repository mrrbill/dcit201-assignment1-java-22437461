// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 3: Polymorphism (Staff Payroll)
public class Employee {

    // Private fields
    private String name;
    private String staffId;
    private double monthlySalary;

    // Constructor
    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for staff ID
    public String getStaffId() {
        return staffId;
    }

    // Calculate pay
    public double calculatePay() {
        return monthlySalary;
    }

    // Get employee role
    public String getRole() {
        return "Salaried";
    }

    // Display employee information
    @Override
    public String toString() {

        return "Staff ID: " + getStaffId()
                + " | Name: " + getName()
                + " | Role: " + getRole()
                + " | Pay: GHS " + String.format("%.2f", calculatePay());
    }
}