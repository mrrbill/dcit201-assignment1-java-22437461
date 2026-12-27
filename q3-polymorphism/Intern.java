// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 3: Polymorphism (Staff Payroll)
public class Intern extends Employee {

    // Constructor
    public Intern(String name, String staffId) {

        super(name, staffId, 1200);
    }

    // Return role
    @Override
    public String getRole() {
        return "Intern";
    }
}