// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 3: Polymorphism (Staff Payroll)
public class PayrollTest {

    public static void main(String[] args) {

        // Create an Employee array
        Employee[] staff = {

            new Employee("Ama Mensah", "EMP001", 3000),

            new HourlyEmployee("Kwame Asante", "EMP002", 20, 180),

            new CommissionEmployee("Akosua Boateng", "EMP003",
                    2000, 10000, 0.05),

            new Intern("Yaw Owusu", "EMP004")
        };

        // Display employee information
        System.out.println("===== EMPLOYEE DETAILS =====");

        for (Employee employee : staff) {

            System.out.println(employee);
        }

        // Display total payroll
        System.out.println("\n===== TOTAL PAYROLL =====");

        System.out.printf(
            "Total Payroll: GHS %.2f%n",
            Payroll.totalPayroll(staff)
        );

        // Display bonus calculations
        System.out.println("\n===== BONUS CALCULATIONS =====");

        System.out.printf(
            "10%% Bonus for Ama: GHS %.2f%n",
            Payroll.calculateBonus(staff[0])
        );

        System.out.printf(
            "20%% Bonus for Ama: GHS %.2f%n",
            Payroll.calculateBonus(staff[0], 20)
        );

        // Describe every employee
        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {

            System.out.println(Payroll.describe(employee));
        }
    }
}