package ru.mirea.stolbikov;

class MathFunc implements MathCalculable {
    @Override
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    @Override
    public double abs(double num) {
        return Math.abs(num);
    }

    public double circleLength(double radius) {
        return 2 * PI * radius;
    }

    public double circleArea(double radius) {
        return PI * power(radius, 2);
    }
}