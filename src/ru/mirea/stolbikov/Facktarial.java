package ru.mirea.stolbikov;

public class Facktarial {
    private int number;

    public  Facktarial(int number){
        setNumber(number);
    }

    public void setNumber(int number){
        if (number <0){
            System.out.println("Число не может быть отрицательным");
            this.number = -1;
        }else {
            this.number = number;
        }
    }
    public long calculate(){
        if (number < 0){
            return -1;
        }
        if (number==0){
            return 1;
        }else {
            long result = 1;
            for (int i = 1; i<=number; i++){
                result *= i;
            }
            return result;
        }
    }
}
