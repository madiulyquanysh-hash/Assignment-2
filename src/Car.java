public class Car extends Vehicle {
    private int numberOfDoors;
    public Car(String model, int year, double basePrice, int numberOfDoors) {
        super(model, year, basePrice);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public double calculateInsuranceFee() {
        return (getBasePrice() * 0.05) + (getAge(2026) * 100);
    }

    @Override
    public void performService() {
        System.out.println("Car " + getModel() + ": Oil changed and tires rotated.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 10000;
    }

    @Override
    public String toString() {
        return super.toString() + ", Doors: " + numberOfDoors;
    }
}