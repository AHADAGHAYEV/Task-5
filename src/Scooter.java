public class Scooter implements Transport {

    private final double ratePerKm = 0.8;
    private final double speed = 25;

    @Override
    public double calculateFare(double distance) {
        return distance * ratePerKm;
    }

    @Override
    public double calculateFare(double distance, int passengers) {
        return distance * ratePerKm + 2; // start fee
    }

    @Override
    public double calculateTime(double distance) {
        return distance / speed;
    }

    @Override
    public String getTransportInfo() {
        return "Scooter | Rate: " + ratePerKm + " AZN/km | Speed: " + speed + " km/h";
    }
}

