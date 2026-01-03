public class Bus extends Vehicle {
    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public double calculateInsuranceFee() {
        return (getBasePrice() * 0.08) + (passengerCapacity * 50);
    }

    @Override
    public void performService() {
        System.out.println("Bus " + getModel() + ": Safety check and brake service completed.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 20000;
    }

    @Override
    public String toString() {
        return super.toString() + ", Capacity: " + passengerCapacity;
    }
}
