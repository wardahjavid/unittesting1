package com.pluralsight;

public class Car {
    private String make;
    private String model;
    private int speed;
    public Car() {

    }

    public Car(int speed, String make, String model) {
        this.speed = speed;
        this.make = make;
        this.model = model;


    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void brake(int changeInSpeed) {
        if (changeInSpeed > this.speed) {
            this.speed = 0;
        } else {
            this.speed -= changeInSpeed;
        }
    }
}

