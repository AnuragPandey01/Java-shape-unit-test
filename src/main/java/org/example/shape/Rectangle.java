package org.example.shape;

import org.example.shape.exceptions.InvalidDimensionException;

public class Rectangle implements Shape{

    private final double length;
    private final double breadth;

    public Rectangle(double length, double breadth){
        validateAndThrow(length,breadth);
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public double area() {
        return length*breadth;
    }

    @Override
    public double perimeter() {
        return 2*(length+breadth);
    }

    private static void validateAndThrow(double length, double breadth){
        if (length <= 0 || breadth <= 0) throw new InvalidDimensionException();
    }
}
