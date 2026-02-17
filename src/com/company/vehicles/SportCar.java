package com.company.vehicles;

import com.company.details.Engine;
import com.company.professions.Driver;

public class SportCar extends Car{
    private double maxSpeed;

    public SportCar(){}

    public SportCar(String carBrand, String carClass, double weight,
                    Driver driver, Engine engine, double maxSpeed){
        super(carBrand, carClass, weight, driver, engine);
        this.maxSpeed = maxSpeed;
    }

    public double getMaxSpeed() {
        return this.maxSpeed;
    }

    public void setMaxSpeed(double maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    @Override
    public void start(){
        System.out.println("Спорткар поехал");
    }
    @Override
    public String toString(){
        return super.toString() + " предельная скорость: " + maxSpeed + " км/ч";
    }
}
