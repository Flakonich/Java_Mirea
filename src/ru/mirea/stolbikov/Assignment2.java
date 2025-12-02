package ru.mirea.stolbikov;
import java.util.Date;
import java.util.Scanner;

public class Assignment2 {
    public static void execute() {
        Scanner scanner = new Scanner(System.in);

        Date currentDate = new Date();
        System.out.println("Текущая дата: " + currentDate);

        System.out.println("\nВведите дату для сравнения:");
        System.out.print("Год: ");
        int year = scanner.nextInt();
        System.out.print("Месяц (1-12): ");
        int month = scanner.nextInt();
        System.out.print("День: ");
        int day = scanner.nextInt();
        System.out.print("Часы (0-23): ");
        int hours = scanner.nextInt();
        System.out.print("Минуты (0-59): ");
        int minutes = scanner.nextInt();

        // Создаем дату из введенных данных
        Date userDate = new Date(year - 1900, month - 1, day, hours, minutes);

        System.out.println("\nРезультат сравнения:");
        System.out.println("Текущая дата: " + currentDate);
        System.out.println("Ваша дата: " + userDate);

        if (currentDate.equals(userDate)) {
            System.out.println("Даты совпадают!");
        } else if (currentDate.before(userDate)) {
            System.out.println("Текущая дата раньше введенной");
        } else {
            System.out.println("Текущая дата позже введенной");
        }

        scanner.close();
    }
}