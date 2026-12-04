package Mastery;

public class Car extends Vehicle {
    private int numDoors;
    
    public Car(String make, String model, int doors) {
        super(make, model);
        numDoors = doors;
    }
    
    public String toString() {
        return super.toString() + ", Car, Doors: " + numDoors;
    }
}