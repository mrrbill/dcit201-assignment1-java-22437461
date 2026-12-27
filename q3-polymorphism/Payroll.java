// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 3: Polymorphism (Staff Payroll)
public class Payroll {

    // Calculate total payroll
    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {

            total += employee.calculatePay();
        }

        return total;
    }

    // Calculate 10% bonus
    public static double calculateBonus(Employee e) {

        return e.calculatePay() * 0.10;
    }

    // Calculate bonus using a given percentage
    public static double calculateBonus(Employee e, double percent) {

        return e.calculatePay() * (percent / 100);
    }

    // Describe employee using pattern matching
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {

            return hourly.getName()
                    + " worked " + hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee commission) {

            return commission.getName()
                    + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + ".";

        } else {

            return e.getName() + " is on a fixed amount.";
        }
    }
}