public class Bicycle implements Transport {

    private final double ratePerKm = 0.2;
    private final double speed = 15;

    @Override
    public double calculateFare(double distance) {
        return distance * ratePerKm;
    }

    @Override
    public double calculateFare(double distance, int passengers) {
        return distance * ratePerKm; // yalnız 1 nəfər
    }

    @Override
    public double calculateTime(double distance) {
        return distance / speed;
    }

    @Override
    public String getTransportInfo() {
        return "Bicycle | Rate: " + ratePerKm + " AZN/km | Speed: " + speed + " km/h";
    }
}
