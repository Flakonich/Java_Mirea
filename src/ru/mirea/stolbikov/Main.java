package ru.mirea.stolbikov;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестирование фигур ===");

        Shape s1 = new Circle(5.5, "RED", false);
        System.out.println(s1);
        System.out.println("Area: " + s1.getArea());
        System.out.println("Perimeter: " + s1.getPerimeter());
        System.out.println("Color: " + s1.getColor());
        System.out.println("Filled: " + s1.isFilled());

        Circle c1 = (Circle)s1;
        System.out.println(c1);
        System.out.println("Area: " + c1.getArea());
        System.out.println("Perimeter: " + c1.getPerimeter());
        System.out.println("Color: " + c1.getColor());
        System.out.println("Filled: " + c1.isFilled());
        System.out.println("Radius: " + c1.getRadius());

        Shape s3 = new Rectangle(1.0, 2.0, "RED", false);
        System.out.println(s3);
        System.out.println("Area: " + s3.getArea());
        System.out.println("Perimeter: " + s3.getPerimeter());
        System.out.println("Color: " + s3.getColor());

        Rectangle r1 = (Rectangle)s3;
        System.out.println(r1);
        System.out.println("Area: " + r1.getArea());
        System.out.println("Color: " + r1.getColor());
        System.out.println("Length: " + r1.getLength());

        Shape s4 = new Square(6.6);
        System.out.println(s4);
        System.out.println("Area: " + s4.getArea());
        System.out.println("Color: " + s4.getColor());

        Rectangle r2 = (Rectangle)s4;
        System.out.println(r2);
        System.out.println("Area: " + r2.getArea());
        System.out.println("Color: " + r2.getColor());

        Square sq1 = (Square)r2;
        System.out.println(sq1);
        System.out.println("Area: " + sq1.getArea());
        System.out.println("Color: " + sq1.getColor());
        System.out.println("Side: " + sq1.getSide());
        System.out.println("Length: " + sq1.getLength());

        System.out.println("\n=== Тестирование движущихся объектов ===");

        MovablePoint point = new MovablePoint(0, 0, 1, 1);
        System.out.println("Point: " + point);
        point.moveUp();
        point.moveRight();
        System.out.println("After moving up and right: " + point);

        MovableCircle circle = new MovableCircle(0, 0, 2, 2, 5);
        System.out.println("Circle: " + circle);
        circle.moveDown();
        circle.moveLeft();
        System.out.println("After moving down and left: " + circle);

        MovableRectangle rect = new MovableRectangle(0, 0, 10, 5, 3, 3);
        System.out.println("Rectangle: " + rect);
        rect.moveRight();
        rect.moveUp();
        System.out.println("After moving right and up: " + rect);
    }
}