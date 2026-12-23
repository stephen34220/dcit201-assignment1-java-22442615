//Dankwah Stephen Offei
// 22442615
// Question 3: Polymorphism
public class Payroll {
    private static final double DEFAULT_BONUS_PERCENT = 10.0;

    public static double totalPayroll(Employee[] staff) {
        if (staff == null) {
            return 0.0;
        }
        double total = 0.0;
        for (Employee employee : staff) {
            if (employee != null) {
                total += employee.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, DEFAULT_BONUS_PERCENT);
    }

    public static double calculateBonus(Employee e, double percent) {
        if (e == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        if (percent < 0) {
            throw new IllegalArgumentException("Bonus percentage cannot be negative.");
        }
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e == null) {
            return "No employee record.";
        }
        if (e instanceof HourlyEmployee h) {
            return String.format("%s worked %.1f hours.", h.getName(), h.getHoursWorked());
        } else if (e instanceof CommissionEmployee c) {
            return String.format("%s made GHS %.2f in sales.", c.getName(), c.getSalesTotal());
        } else {
            return String.format("%s is on a fixed amount.", e.getName());
        }
    }
}