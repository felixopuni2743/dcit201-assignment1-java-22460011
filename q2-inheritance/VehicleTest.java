// Name: FELIX OPUNI BOADU
// Student ID: 22460011
// Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1000-24", 10, 5),
            new Trotro("GR-1234-24", 15, 5, "Madina - Circle"),
            new Taxi("GR-5678-24", 10, true),
            new IntercityBus("GR-9012-24", 45, 30, "STC"),
            new VipBus("GR-3456-24", 30, 50, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
}