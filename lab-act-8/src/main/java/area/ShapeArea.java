/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package area;

/**
 *
 * @author sen
 */
import java.util.Scanner;

public class ShapeArea implements Area {

    @Override
    public void circle() {
        Scanner in1 = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        double radius = in1.nextInt();
        double areaOfCircle = 3.142 * radius * radius;
        System.out.print("Area of the circle is " + areaOfCircle);
    }

    @Override
    public void square() {
        Scanner in2 = new Scanner(System.in);
        System.out.println("Enter the length of the side of the square");
        double side = in2.nextInt();
        double areaOfSquare = side * side;
        System.out.println("Area of the square is " + areaOfSquare);
    }

    @Override
    public void rectangle() {
        Scanner in3 = new Scanner(System.in);
        System.out.println("Enter the length of the Rectangle");
        double length = in3.nextInt();

        System.out.println("Enter the width of the Rectangle");
        double width = in3.nextInt();

        double areaOfRectangle = length * width;
        System.out.println("Area of the Rectangle is " + areaOfRectangle);
    }

    @Override
    public void triangle() {
        Scanner in4 = new Scanner(System.in);
        System.out.println("Enter the base of the Triangle");
        double base = in4.nextInt();

        System.out.println("Enter the height of the Triangle");
        double height = in4.nextInt();

        double areaOfTriangle = 0.5 * base * height;
        System.out.println("Area of the Triangle is " + areaOfTriangle);
    }

    public static void main(String[] args) {
        ShapeArea shapeAreaCalculator = new ShapeArea();

        shapeAreaCalculator.circle();
        shapeAreaCalculator.square();
        shapeAreaCalculator.rectangle();
        shapeAreaCalculator.triangle();
    }
}
