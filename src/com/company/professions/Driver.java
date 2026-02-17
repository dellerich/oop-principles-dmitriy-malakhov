package com.company.professions;

import com.company.vehicles.Car;

public class Driver extends Person {
    private int driverExperience;

    public Driver(){}

    public Driver(String fullName, int driverExperience) {
        super(fullName);
        this.driverExperience = driverExperience;
    }

    public int getDriverExperience() {
        return this.driverExperience;
    }

    public void setDriverExperience(int driverExperience) {
        this.driverExperience = driverExperience;
    }

    @Override
    public String toString() {
        return "Водитель: " + super.toString() + ", стаж работы: "  + this.driverExperience + " лет";
    }
}
