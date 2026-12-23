//Dankwah Stephen Offei
// 22442615
// Question 2: Inheritance
public class IntercityBus extends Vehicle {
    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    // Does NOT override calculateFare(); inherits Vehicle.calculateFare(double km)

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}