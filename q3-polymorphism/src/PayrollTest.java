//Dankwah Stephen Offei
// 22442615
// Question 3: Polymorphism
public class PayrollTest {
    public static void main(String[] args) {
        Employee salaried = new Employee("Ama Mensah", "STF-001", 4500.0);
        Employee hourly = new HourlyEmployee("Kwame Boateng", "STF-002", 25.0, 175.0);
        Employee commission = new CommissionEmployee("Efua Owusu", "STF-003", 2000.0, 15000.0, 0.05);
        Employee intern = new Intern("Kofi Asante", "STF-004");

        Employee[] staff = { salaried, hourly, commission, intern };

        System.out.println("=== Staff Payroll ===");
        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        double customPercent = 15.0;
        System.out.printf("%nBonus for %s (%s):%n", salaried.getName(), salaried.getStaffId());
        System.out.printf("  Default (10%%): GHS %.2f%n", Payroll.calculateBonus(salaried));
        System.out.printf("  Custom (%.1f%%): GHS %.2f%n", customPercent, Payroll.calculateBonus(salaried, customPercent));

        System.out.println("\n=== Employee Descriptions ===");
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}