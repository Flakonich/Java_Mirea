package ru.mirea.stolbikov;
import java.util.Date;

public class Assignment3 {
    public static void execute() {
        // Создаем студента с датой рождения
        // 15 августа 2003 года (год-1900, месяц с 0)
        Date birthDate = new Date(103, 7, 15);
        Student student = new Student("Петров Иван", 20, birthDate);

        System.out.println("Информация о студенте:");
        System.out.println(student);

        System.out.println("\nДата рождения в разных форматах:");
        System.out.println("Короткий формат: " + student.formatBirthDate("short"));
        System.out.println("Средний формат: " + student.formatBirthDate("medium"));
        System.out.println("Полный формат: " + student.formatBirthDate("long"));

        // Создаем еще одного студента
        System.out.println("\nЕще один студент:");
        Date birthDate2 = new Date(105, 2, 10); // 10 марта 2005
        Student student2 = new Student("Сидорова Анна", 18, birthDate2);
        System.out.println(student2);
        System.out.println("Дата рождения (короткий): " + student2.formatBirthDate("short"));
    }
}