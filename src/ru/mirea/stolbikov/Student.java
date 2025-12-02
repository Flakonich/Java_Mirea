package ru.mirea.stolbikov;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Student {
    private String name;
    private int age;
    private Date birthDate;

    public Student(String name, int age, Date birthDate) {
        this.name = name;
        this.age = age;
        this.birthDate = birthDate;
    }

    public String formatBirthDate(String formatType) {
        SimpleDateFormat formatter;

        switch (formatType.toLowerCase()) {
            case "short":
                formatter = new SimpleDateFormat("dd.MM.yy");
                break;
            case "medium":
                formatter = new SimpleDateFormat("dd MMM yyyy");
                break;
            case "long":
                formatter = new SimpleDateFormat("dd MMMM yyyy 'года'");
                break;
            default:
                formatter = new SimpleDateFormat("dd.MM.yyyy");
        }

        return formatter.format(birthDate);
    }

    @Override
    public String toString() {
        return "Студент: " + name + ", Возраст: " + age +
                ", Дата рождения: " + formatBirthDate("medium");
    }
}