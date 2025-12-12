package ru.mirea.stolbikov;

public class TestBall {
    public static void main(String[] args) {
        System.out.println("=== Пример класса Ball ===");

        Ball b1 = new Ball(100, 100);
        System.out.println("Создан мяч: " + b1);

        System.out.println("Координаты мяча: x=" + b1.getX() + ", y=" + b1.getY());

        b1.move(30, 15);
        System.out.println("После перемещения: " + b1);

        b1.setX(50);
        b1.setY(50);
        System.out.println("После setX/setY: " + b1);

        b1.setXY(75, 25);
        System.out.println("После setXY: " + b1);

        Ball b2 = new Ball();
        System.out.println("\nМяч создан конструктором по умолчанию: " + b2);
        b2.setXY(10, 20);
        System.out.println("После setXY: " + b2);
        b2.move(5, 5);
        System.out.println("После move: " + b2);
    }
}