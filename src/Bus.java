public class Bus implements Transport {

    private final double ratePerKm = 0.5;
    private final double speed = 40;

    @Override
    public double calculateFare(double distance) {
        return distance * ratePerKm;
    }

    @Override
    public double calculateFare(double distance, int passengers) {
        return distance * ratePerKm * passengers * 0.8; // endirim
    }

    @Override
    public double calculateTime(double distance) {
        return distance / speed;
    }

    @Override
    public String getTransportInfo() {
        return "Bus | Rate: " + ratePerKm + " AZN/km | Speed: " + speed + " km/h";
    }
}

