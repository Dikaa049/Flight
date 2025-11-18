public class Main {
    public static void main(String[] args) {
        Flight flight = new Flight();

        flight.addPassenger("Oscar");
        flight.addPassenger("Budi");
        flight.addPassenger("Siti");

        flight.displayPassengers();

        System.out.println("\nMenghapus penumpang...");
        flight.removePassenger("siTi");

        flight.displayPassengers();
    }
}
