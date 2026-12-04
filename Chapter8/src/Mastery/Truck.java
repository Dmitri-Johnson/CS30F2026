package Mastery;

public class Truck extends Vehicle {
    private double payloadCapacity;
    
    public Truck(String make, String model, double capacity) {
        super(make, model);
        payloadCapacity = capacity;
    }
    
    public String toString() {
        return super.toString() + ", Truck, Capacity: " + payloadCapacity + " tons";
    }
}