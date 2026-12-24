// Name: David Doe | Student ID: 22492645 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GT-5678-23", 10.00, true),
            new IntercityBus("AS-2468-22", 50, 40.00, "STC"),
            new VipBus("GW-1357-25", 30, 40.00, "VIP Transport", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}