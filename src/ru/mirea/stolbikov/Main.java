package ru.mirea.stolbikov;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Задание 1
        System.out.println("Начинается выполнение первого задания...");
        Task1 task1 = new Task1();
        task1.task1Zapusk();

        // Задание 2
        System.out.println("Выполняем второе задание");
        System.out.println("Какой длинной будет массив ?");
        Task2 task2 = new Task2();
        task2.task2();

        // Задание 3
        System.out.println("Выполняем третье задание");
        Task3 task3 = new Task3();
        task3.task3(args);
        System.out.println("закончили третье");

        //Задание 4
        System.out.println("Начинаем четвёртое задание");
        Task4 task4 = new Task4();
        task4.task4();
        System.out.println("Завершили четвёртое задание");

        // Задание 5
        System.out.println("Начинаем пятое задание");
        System.out.println("Введите число, фактариал, которого вы хотите узнать");
        Facktarial number = new Facktarial(scanner.nextInt());
        System.out.println("Фактариал равен " + number.calculate());

    }
}