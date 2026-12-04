package Mastery;

public class VehicleDemo {
    public static void main(String[] args) {
        Car myCar = new Car("Honda", "Civic", 4);
        Truck myTruck = new Truck("Ford", "F-150", 2.5);
        Minivan myVan = new Minivan("Chrysler", "Pacifica", 7);
        
        System.out.println(myCar);
        System.out.println(myTruck);
        System.out.println(myVan);
    }
}