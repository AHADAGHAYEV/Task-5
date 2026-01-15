public static void main(String[] args) {

    TransportType userChoice = TransportType.TAXI;
    double distance = 10.0;
    int passengers = 2;

    Transport transport = TransportManager.getTransport(userChoice);


    System.out.println("Transport Info: " + transport.getTransportInfo());

    System.out.println("Distance: " + distance + " km");
    System.out.println("Passengers: " + passengers);

    System.out.println("Total Fare: "
            + transport.calculateFare(distance, passengers) + " AZN");

    System.out.println("Estimated Time: "
            + transport.calculateTime(distance) + " hours");
}
