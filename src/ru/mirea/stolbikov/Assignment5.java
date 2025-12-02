package ru.mirea.stolbikov;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Assignment5 {
    public static void execute() {
        final int ELEMENTS_COUNT = 50000;

        System.out.println("Сравнение ArrayList и LinkedList");
        System.out.println("=================================");
        System.out.println("Количество элементов: " + ELEMENTS_COUNT);

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        // 1. Добавление в конец
        System.out.println("\n1. Добавление в конец:");
        long start = System.currentTimeMillis();
        for (int i = 0; i < ELEMENTS_COUNT; i++) {
            arrayList.add(i);
        }
        long end = System.currentTimeMillis();
        System.out.println("ArrayList: " + (end - start) + " мс");

        start = System.currentTimeMillis();
        for (int i = 0; i < ELEMENTS_COUNT; i++) {
            linkedList.add(i);
        }
        end = System.currentTimeMillis();
        System.out.println("LinkedList: " + (end - start) + " мс");

        // 2. Добавление в начало
        System.out.println("\n2. Добавление в начало (1000 элементов):");
        arrayList.clear();
        linkedList.clear();

        start = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            arrayList.add(0, i);
        }
        end = System.currentTimeMillis();
        System.out.println("ArrayList: " + (end - start) + " мс");

        start = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
            linkedList.add(0, i);
        }
        end = System.currentTimeMillis();
        System.out.println("LinkedList: " + (end - start) + " мс");

        // 3. Поиск по индексу
        System.out.println("\n3. Поиск по индексу (10000 операций):");
        start = System.currentTimeMillis();
        for (int i = 0; i < 10000; i++) {
            arrayList.get(i % arrayList.size());
        }
        end = System.currentTimeMillis();
        System.out.println("ArrayList: " + (end - start) + " мс");

        start = System.currentTimeMillis();
        for (int i = 0; i < 10000; i++) {
            linkedList.get(i % linkedList.size());
        }
        end = System.currentTimeMillis();
        System.out.println("LinkedList: " + (end - start) + " мс");

        // 4. Удаление из начала
        System.out.println("\n4. Удаление из начала (500 элементов):");
        start = System.currentTimeMillis();
        for (int i = 0; i < 500; i++) {
            arrayList.remove(0);
        }
        end = System.currentTimeMillis();
        System.out.println("ArrayList: " + (end - start) + " мс");

        start = System.currentTimeMillis();
        for (int i = 0; i < 500; i++) {
            linkedList.remove(0);
        }
        end = System.currentTimeMillis();
        System.out.println("LinkedList: " + (end - start) + " мс");

        // Выводы
        System.out.println("\n=== ВЫВОДЫ ===");
        System.out.println("• ArrayList быстрее при поиске по индексу");
        System.out.println("• LinkedList быстрее при добавлении/удалении в начале");
        System.out.println("• Выбор зависит от операций, которые будут выполняться чаще");
    }
}