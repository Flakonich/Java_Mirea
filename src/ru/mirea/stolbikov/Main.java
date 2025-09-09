package ru.mirea.stolbikov;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Введите число, фактариал, которого вы хотите узнать");
        Scanner scanner = new Scanner(System.in);
        Facktarial number = new Facktarial(scanner.nextInt());
        System.out.println("Фактариал равен " + number.calculate());
        System.out.println("");
    }
}