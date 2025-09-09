package ru.mirea.stolbikov;
import java.util.Scanner;

public class Task2 {
    Scanner scanner = new Scanner(System.in);
    private int col = scanner.nextInt();
    private int[] array = new int[col];
    private int i = 0;
    private int min = Integer.MAX_VALUE;
    private int max = Integer.MIN_VALUE;
    private int sum = 0;

    public void task2(){
        do {
            System.out.println("Введите переменные массива");
            this.array[i] = scanner.nextInt();
            i++;
        } while (i < this.array.length);

        this.i = 0;

        while (i < array.length) {
            this.sum += this.array[i];
            if (this.min > this.array[i]) {
                this.min = this.array[i];
            }
            if (this.max < this.array[i]) {
                this.max = this.array[i];
            }
            i++;
        }
        System.out.println("Сумма массива: " + this.sum + " Минимальный элемент массива: " + this.min + " Максимальный элемент массива: "+ this.max);
    }
}