package com.company.figure;

public class Rectangle extends Shape {
    private int coordinateX1, coordinateX2;
    private int coordinateY1, coordinateY2;

    public Rectangle() {}

    public Rectangle(String color, int coordinateX1, int coordinateY1, int coordinateX2, int coordinateY2) {
        super(color);
        this.coordinateX1 = coordinateX1;
        this.coordinateY1 = coordinateY1;
        this.coordinateX2 = coordinateX2;
        this.coordinateY2 = coordinateY2;

    }

    public int getCoordinateX1() {
        return this.coordinateX1;
    }

    public void setCoordinateX1(int coordinateX1) {
        this.coordinateX1 = coordinateX1
    }

    public int getCoordinateX2() {
        return this.coordinateX2;
    }

    public void setCoordinateX2(int coordinateX2) {
        this.coordinateX2 = coordinateX2;
    }

    public int getCoordinateY1() {
        return this.coordinateY1;
    }

    public void setCoordinateY1(int coordinateY1) {
        this.coordinateY1 = coordinateY1;
    }

    public int getCoordinateY2() {
        return this.coordinateY2;
    }

    public void setCoordinateY2(int coordinateY2) {
        this.coordinateY2 = coordinateY2;
    }

    @Override
    public void draw() {
        System.out.println("Рисуем прямоугольник, цвет " + this.getColor() +" с координатами от одной точки (" + this.coordinateX1 + ";" + this.coordinateY1 +
                ") до другой точки (" + this.coordinateX2 + ";" + this.coordinateY2 + ")");
    }
}

