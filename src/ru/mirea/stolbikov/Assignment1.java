package ru.mirea.stolbikov;

import java.util.Date;
public class Assignment1 {
    public static void execute() {
        String developerName = "Иванов";

        // Дата получения задания
        Date assignmentReceived = new Date();

        System.out.println("Фамилия разработчика: " + developerName);
        System.out.println("Дата и время получения задания: " + assignmentReceived);

        // Имитируем выполнение задания
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Дата сдачи задания
        Date assignmentSubmitted = new Date();
        System.out.println("Дата и время сдачи задания: " + assignmentSubmitted);

        System.out.println("\nС использованием System.currentTimeMillis():");
        long startTime = System.currentTimeMillis();
        long endTime = System.currentTimeMillis();
        System.out.println("Время выполнения: " + (endTime - startTime) + " мс");
    }
}
