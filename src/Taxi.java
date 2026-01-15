public class Taxi implements Transport {

    private final double ratePerKm = 2.0;
    private final double speed = 60;

    @Override
    public double calculateFare(double distance) {
        return distance * ratePerKm;
    }

    @Override
    public double calculateFare(double distance, int passengers) {
        return distance * ratePerKm + (passengers * 1.5); // əlavə sərnişin haqqı
    }

    @Override
    public double calculateTime(double distance) {
        return distance / speed;
    }

    @Override
    public String getTransportInfo() {
        return "Taxi | Rate: " + ratePerKm + " AZN/km | Speed: " + speed + " km/h";
    }
}
