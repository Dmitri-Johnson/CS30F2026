package Mastery;

public class Minivan extends Vehicle {
    private int numSeats;
    
    public Minivan(String make, String model, int seats) {
        super(make, model);
        numSeats = seats;
    }
    
    public String toString() {
        return super.toString() + ", Minivan, Seats: " + numSeats;
    }
}