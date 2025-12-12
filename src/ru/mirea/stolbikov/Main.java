package ru.mirea.stolbikov;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1-2. MovablePoint, MovableCircle, MovableRectangle ===");
        MovablePoint point = new MovablePoint(0, 0, 2, 3);
        System.out.println(point);
        point.moveRight();
        point.moveUp();
        System.out.println("После движения: " + point);

        MovableCircle circle = new MovableCircle(10, 20, 1, 1, 5);
        System.out.println(circle);
        circle.moveLeft();
        circle.moveDown();
        System.out.println("После движения: " + circle);

        MovableRectangle rect = new MovableRectangle(0, 0, 5, 3, 2, 2);
        System.out.println(rect);
        rect.moveRight();
        rect.moveUp();
        System.out.println("После движения: " + rect);

        System.out.println("\n=== 3. Nameable ===");
        Nameable[] nameables = {
                new Planet("Земля"),
                new Car("Toyota"),
                new Animal("Кот")
        };
        for (Nameable n : nameables) {
            System.out.println(n.getName());
        }

        System.out.println("\n=== 4. Priceable ===");
        Priceable[] priceables = {
                new Product("Ноутбук", 50000),
                new Service("Ремонт", 3000)
        };
        for (Priceable p : priceables) {
            System.out.println(p + " Цена: " + p.getPrice());
        }

        System.out.println("\n=== 6-9. Printable ===");
        Printable[] printables = {
                new Book("Война и мир"),
                new Shop("Книжный магазин"),
                new Book("Преступление и наказание")
        };
        for (Printable p : printables) {
            p.print();
        }

        System.out.println("\n=== 11. Convertable ===");
        Convertable converter = new TemperatureConverter(25);
        converter.convert();
    }
}