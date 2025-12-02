package ru.mirea.stolbikov;

import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class Assignment4 {
    public static void execute() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Создание объектов Date и Calendar");
        System.out.println("==================================");

        System.out.print("Введите год: ");
        int year = scanner.nextInt();
        System.out.print("Введите месяц (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Введите число: ");
        int day = scanner.nextInt();
        System.out.print("Введите часы (0-23): ");
        int hours = scanner.nextInt();
        System.out.print("Введите минуты (0-59): ");
        int minutes = scanner.nextInt();

        // 1. Создание объекта Date
        System.out.println("\n1. Объект Date:");
        Date dateObj = new Date(year - 1900, month - 1, day, hours, minutes);
        System.out.println("Созданный объект: " + dateObj);
        System.out.println("Год: " + (dateObj.getYear() + 1900));
        System.out.println("Месяц: " + (dateObj.getMonth() + 1));
        System.out.println("Число: " + dateObj.getDate());
        System.out.println("Часы: " + dateObj.getHours());
        System.out.println("Минуты: " + dateObj.getMinutes());

        // 2. Создание объекта Calendar
        System.out.println("\n2. Объект Calendar:");
        Calendar calendarObj = Calendar.getInstance();
        calendarObj.set(year, month - 1, day, hours, minutes, 0);

        System.out.println("Созданный объект: " + calendarObj.getTime());
        System.out.println("Год: " + calendarObj.get(Calendar.YEAR));
        System.out.println("Месяц: " + (calendarObj.get(Calendar.MONTH) + 1));
        System.out.println("Число: " + calendarObj.get(Calendar.DAY_OF_MONTH));
        System.out.println("Часы: " + calendarObj.get(Calendar.HOUR_OF_DAY));
        System.out.println("Минуты: " + calendarObj.get(Calendar.MINUTE));

        // Сравнение
        System.out.println("\nСравнение объектов:");
        if (dateObj.equals(calendarObj.getTime())) {
            System.out.println("Оба объекта представляют одинаковую дату");
        } else {
            System.out.println("Объекты представляют разную дату");
        }

        scanner.close();
    }
}