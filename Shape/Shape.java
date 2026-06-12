package com.codewithharry.shape;

class Rectangle {

    int length, width;

    int getLength() {
        return length;
    }

    void setLength(int length) {
        this.length = length;
    }

    int getWidth() {
        return width;
    }

    void setWidth(int width) {
        this.width = width;
    }

    double area() {
        return width * length;
    }
}

class Square {

    int side;

    void setSide(int side) {
        this.side = side;
    }

    int getSide() {
        return side;
    }

    double area() {
        return side * side;
    }
}

class Circle {

    int radius;

    void setRadius(int radius) {
        this.radius = radius;
    }

    int getRadius() {
        return radius;
    }

    double area() {
        return Math.PI * (radius) * (radius);
    }
}

class Cylinder extends Circle {

    int height;

        void setHeight(int height) {
        this.height = height;
    }

    int getHeight() {
        return height;
    }

    double volume() {
        return (Math.PI) * (radius) * (radius) * (height);
    }
}

class Sphere {

    double radius;

    void setRadius(double radius) {
        this.radius = radius;
    }

    double getRadius() {
        return radius;
    }
//4πr2

    double surfaceArea() {
        double surface = 4 * (Math.PI) * radius * radius; // 1809.55737
        return surface;
    }

    // 4/3 pi *r*r*r
    double volume() {
        return 4 / 3 * Math.PI * radius * radius * radius;
    }
}

public class Shape {

    public static void main(String[] args) {
        // Rectangle
        System.out.println("\nRectangle area");
        Rectangle rc = new Rectangle();
        rc.setLength(12);
        rc.setWidth(4);
        System.out.println(rc.area());

        // Square
        System.out.println("\nSquare area");
        Square sq = new Square();
        sq.setSide(12);
        System.out.println(sq.area());

        //Circle
        System.out.println("\nCircle area");
        Circle cir = new Circle();
        cir.setRadius(12);
        System.out.println(cir.area());

        //Cylinder
        System.out.println("\nCylinder With Inheritace of Circle Class");
        Cylinder cy = new Cylinder();
        cy.setHeight(4);
        cy.setRadius(12);
        System.out.println(cy.volume());

        //Sphere
        System.out.println("\nSphere Area and Volume");
        Sphere sp = new Sphere();
        sp.setRadius(12);
        System.out.println(sp.volume());
        System.out.println(sp.surfaceArea()+"\n");
    }
}
