//Dankwah Stephen Offei
// 22442615
// Question 3: Polymorphism
public class CommissionEmployee extends Employee {
    private final double salesTotal;
    private final double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        if (salesTotal < 0) {
            throw new IllegalArgumentException("Sales total cannot be negative.");
        }
        if (commissionRate < 0) {
            throw new IllegalArgumentException("Commission rate cannot be negative.");
        }
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (salesTotal * commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}