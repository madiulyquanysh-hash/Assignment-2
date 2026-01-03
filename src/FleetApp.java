import java.util.*;

public class FleetApp {
    private List<Vehicle> vehicles = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new FleetApp().run();
    }

    public void run() {
        while (true) {
            System.out.println("\n--- Fleet Management System ---");
            System.out.println("1. Print all vehicles\n2. Add car\n3. Add bus\n4. Insurance fees\n5. Older than N years\n6. Service all\n7. Quit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> printVehicles();
                case 2 -> addCar();
                case 3 -> addBus();
                case 4 -> showTotalInsurance();
                case 5 -> showOlderThan();
                case 6 -> serviceAll();
                case 7 -> System.exit(0);
            }
        }
    }

    private void printVehicles() {
        if (vehicles.isEmpty()) System.out.println("No vehicles in the fleet");
        else vehicles.forEach(System.out::println);
    }

    private void addCar() {
        System.out.print("Model, Year, Price, Doors: ");
        vehicles.add(new Car(scanner.next(), scanner.nextInt(), scanner.nextDouble(), scanner.nextInt()));
    }

    private void addBus() {
        System.out.print("Model, Year, Price, Capacity: ");
        vehicles.add(new Bus(scanner.next(), scanner.nextInt(), scanner.nextDouble(), scanner.nextInt()));
    }

    private void showTotalInsurance() {
        double total = vehicles.stream().mapToDouble(Vehicle::calculateInsuranceFee).sum();
        System.out.println("Total Fees: " + total);
    }

    private void showOlderThan() {
        System.out.print("Current year and N: ");
        int curr = scanner.nextInt(), n = scanner.nextInt();
        vehicles.stream().filter(v -> v.getAge(curr) > n).forEach(System.out::println);
    }

    private void serviceAll() {
        for (Vehicle v : vehicles) {
            v.performService();
        }
    }
}