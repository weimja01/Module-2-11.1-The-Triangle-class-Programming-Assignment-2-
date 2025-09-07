/*  Jeff Weimer
    Module 2 Assignment 2
    9/7/2025
 */
import java.util.Scanner;

abstract class GeometricObject {
    private String color = "White";
    private boolean filled;

    public GeometricObject(){

    }

    public GeometricObject(String color, boolean filled){
        this.color = color;
        this.filled = filled;

    }

    public String getColor() {
        return color;
    }

    public void setcolor(String color){
        this.color = color;
    }

    public boolean isFilled(){
        return filled;
    }

    public void setFilled(boolean filled){
        this.filled = filled;
    }

    @Override
    public String toString(){
        return "Color is: " + color + "\n" +
        "Is Filled: " + filled;
    }

    public abstract double getArea();
    public abstract double getPerimeter();
}

class Triangle extends GeometricObject{
    private double side1 = 1.0;
    private double side2 = 1.0;
    private double side3 = 1.0;

    public Triangle(){
        super();
    }

    public Triangle(double side1, double side2, double side3){
        super();
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;

    }
    
    public Triangle(double side1, double side2, double side3, String color, boolean filled){
        super(color, filled);
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public double getSide1(){
        return side1;
    }

    public double getSide2(){
        return side2;

    }

    public double getSide3(){
        return side3;
    }

    @Override
    public double getArea(){
        double s = (side1 + side2 + side3) / 2.0;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    @Override
    public double getPerimeter(){
        return side1 + side2 + side3;

    }

    @Override
    public String toString(){
        return "Triangle: Side 1 = " + side1 + " Side 2 = " + side2 + " Side 3 = " + side3;
    }
}

  class TestTriangle {
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);
            //ask user for triangle sides
            System.out.println("Enter three sides of the triangle: ");
            double side1 = input.nextDouble();
            double side2 = input.nextDouble();
            double side3 = input.nextDouble();
            //ask user for color
            System.out.println("Enter the color: ");
            String color = input.next();
            //ask user for filled status
            System.out.println("Is the triangle filled? (true/false)");
            boolean filled = input.nextBoolean();

            Triangle triangle = new Triangle(side1, side2, side3, color, filled);

            System.out.println("\n"+ triangle.toString());
            System.out.printf("Area: %.2f%n", triangle.getPerimeter());
            System.out.printf("Perimeter: %.2f%n", triangle.getPerimeter());
            System.out.println("Color: " + triangle.getColor());
            System.out.println("Filled: " + triangle.isFilled());
            input.close();
        }
    }


