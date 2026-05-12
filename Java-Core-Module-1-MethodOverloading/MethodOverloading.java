/*
 * Method Overloading in Java:
 * Method overloading means defining multiple methods
 * with the same name but different parameters.
 *
 * It is an example of Compile-Time Polymorphism.
 */

public class MethodOverloading {

    // Method to calculate area of square
    void calculateArea(int side) {
        int area = side * side;
        System.out.println("Area of Square: " + area);
    }

    // Method to calculate area of rectangle
    void calculateArea(int length, int breadth) {
        int area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }

    // Method to calculate area of circle
    void calculateArea(double radius) {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }

    public static void main(String[] args) {

        // Creating object
        MethodOverloading obj = new MethodOverloading();
        // Calling overloaded methods
        obj.calculateArea(5);        // square
        obj.calculateArea(4, 6);     // rectangle
        obj.calculateArea(3.5);      // circle
    }
}