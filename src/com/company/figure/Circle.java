package com.company.figure;

public class Circle extends Shape {
    private int coordinateX;
    private int coordinateY;

    public Circle() {}

    public Circle(String color, int coordinateX, int coordinateY) {
        super(color);
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
    }

    public int getCoordinateX() {
        return this.coordinateX;
    }

    public void setCoordinateX(int coordinateX) {
        this.coordinateX = coordinateX;
    }

    public int getCoordinateY() {
        return this.coordinateY;
    }

    public void setCoordinateY(int coordinateY) {
        this.coordinateY = coordinateY;
    }

    @Override
    public void draw() {
        System.out.println("Рисуем круг, цвет "  + this.getColor() + " с центром в точке (" + this.coordinateX + ";" + this.coordinateY + ")");
    }
}
