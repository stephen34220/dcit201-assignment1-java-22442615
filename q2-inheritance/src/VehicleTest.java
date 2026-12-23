//Dankwah Stephen Offei
// 22442615
// Question 2: Inheritance
public class VehicleTest {
    public static void main(String[] args) {
        double distanceKm = 20.0;

        Vehicle[] fleet = {
            new Vehicle("GR-1001-24", 12, 10.0),
            new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
            new Taxi("GW-4521-24", 8.0, true),
            new IntercityBus("GT-8890-24", 45, 30.0, "STC"),
            new VipBus("GR-9900-24", 40, 45.0, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : fleet) {
            double fare = vehicle.calculateFare(distanceKm);
            System.out.println(vehicle.getDetails() + String.format(" | 20 km Fare: GHS %.2f", fare));
        }
    }
}