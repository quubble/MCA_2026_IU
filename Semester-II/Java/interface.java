
interface Shape
{
    // Variable in interface
    String colour = "Blue";

    // Abstract methods
    double area();
    double perimeter();
}

// Circle class implementing Shape interface
class Circle implements Shape
{
    double radius = 5;

    public double area()
    {
        return 3.14 * radius * radius;
    }

    public double perimeter()
    {
        return 2 * 3.14 * radius;
    }
}

// Rectangle class implementing Shape interface
class Rectangle implements Shape
{
    double length = 10;
    double breadth = 5;

    public double area()
    {
        return length * breadth;
    }

    public double perimeter()
    {
        return 2 * (length + breadth);
    }
}

// Main class
public class Main
{
    public static void main(String[] args)
    {
        Circle c = new Circle();

        System.out.println("----- CIRCLE -----");
        System.out.println("Colour: " + Shape.colour);
        System.out.println("Area: " + c.area());
        System.out.println("Perimeter: " + c.perimeter());

        Rectangle r = new Rectangle();

        System.out.println("\n----- RECTANGLE -----");
        System.out.println("Colour: " + Shape.colour);
        System.out.println("Area: " + r.area());
        System.out.println("Perimeter: " + r.perimeter());
    }
}
