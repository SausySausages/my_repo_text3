package com.myproject;

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle("Toyota", "Corolla", 2010);
        vehicle.startEngine();
        vehicle.stopEngine();
        System.out.println("Vehicle: " + vehicle.getMake() + " " + vehicle.getModel() + " (" + vehicle.getYear() + ")");

        Car car = new Car("Honda", "Civic", 2022, 4, "Blue");
        car.startEngine();
        car.honk();
        car.openTrunk();
        car.stopEngine();
        System.out.println("Car: " + car.getMake() + " " + car.getModel() + " (" + car.getYear() + "), " +
                car.getNumberOfDoors() + " doors, Color: " + car.getColor());
    }
}
