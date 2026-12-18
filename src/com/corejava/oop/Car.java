package com.corejava.oop;

/**
 * A simple class with fields, constructors and methods.
 */
public class Car {

    private int wheels = 4;
    private String color = "Red";

    public Car() {
    }

    public Car(int wheels, String color) {
        this.wheels = wheels;
        this.color = color;
    }

    public void start() {
        System.out.println(color + " car has started.");
    }

    public void run(int speed) {
        System.out.println(color + " car is running at " + speed + " km/h");
    }

    public void printProperties() {
        System.out.println("Color: " + color + ", wheels: " + wheels);
    }

    public static void main(String[] args) {
        Car defaultCar = new Car();
        defaultCar.start();
        defaultCar.run(60);
        defaultCar.printProperties();

        Car whiteCar = new Car(4, "White");
        whiteCar.start();
        whiteCar.run(70);
        whiteCar.printProperties();
    }
}
