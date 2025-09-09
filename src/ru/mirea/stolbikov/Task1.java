package ru.mirea.stolbikov;

public class Task1 {
    int[] number = {1, 2};
    int col = 0;
    double sum = 0;

    public void task1Zapusk() {
        for (int numbers: this.number){
            this.col += 1;
            this.sum += numbers;
        }
        System.out.println("Привет, сумма массива: " + this.sum + "; Средне арифмсетическое массива: "+ this.sum/this.col);
    }
}