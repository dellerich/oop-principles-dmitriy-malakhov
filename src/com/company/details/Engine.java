package com.company.details;

public class Engine {
    private double power;
    private String manufacturer;

    public Engine(){}

    public Engine(double capacity, String manufacturer) {
        this.power = capacity;
        this.manufacturer = manufacturer;
    }

    public double getCapacity() {
        return this.power;
    }

    public void setCapacity(double capacity) {
        this.power = capacity;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    @Override
    public String toString() {
        return "Двигатель: " + manufacturer + ", мощность: " + power;
    }
}
