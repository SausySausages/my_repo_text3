package com.myproject;

public class Car extends Vehicle {
    private int numberOfDoors;
    private String color;

    public Car(String make, String model, int year, int numberOfDoors, String color) {
        super(make, model, year);
        this.numberOfDoors = numberOfDoors;
        this.color = color;
    }

    public void honk() {
        System.out.println("The car honks: Beep beep!");
    }

    public void openTrunk() {
        System.out.println("The trunk is now open.");
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public String getColor() {
        return color;
    }
}
