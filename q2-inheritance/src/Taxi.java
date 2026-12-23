//Dankwah Stephen Offei
// 22442615
// Question 2: Inheritance
public class Taxi extends Vehicle {
    private static final int TAXI_CAPACITY = 4;
    private static final double AC_SURCHARGE_MULTIPLIER = 1.20;
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }
    

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return airConditioned ? fare * AC_SURCHARGE_MULTIPLIER : fare;
    }

    @Override
    public String getDetails() {
        String acStatus = airConditioned ? "Yes" : "No";
        return super.getDetails() + " | A/C: " + acStatus;
    }
}