package ru.mirea.stolbikov;

public class Main {
    public static void main(String[] args) {
        MathCalculable calc = new MathFunc();

        System.out.println("=== Математические операции ===");
        System.out.println("Число PI: " + MathCalculable.PI);

        double num = -15.5;
        System.out.println("Абсолютное значение " + num + " = " + calc.abs(num));

        double base = 5;
        double exponent = 3;
        System.out.println(base + " в степени " + exponent + " = " + calc.power(base, exponent));

        MathFunc math = new MathFunc();
        double radius = 7.5;
        System.out.println("Длина окружности с радиусом " + radius + " = " + math.circleLength(radius));
        System.out.println("Площадь круга с радиусом " + radius + " = " + math.circleArea(radius));

        System.out.println("\n=== Дополнительные расчеты ===");
        System.out.println("2^10 = " + calc.power(2, 10));
        System.out.println("abs(-100) = " + calc.abs(-100));
        System.out.println("Длина окружности радиусом 1 = " + math.circleLength(1));
        System.out.println("Площадь круга радиусом 2 = " + math.circleArea(2));
    }
}
