package ru.mirea.stolbikov;
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практическая работа 2 ===");
        System.out.println("Реализация класса Author по UML-диаграмме\n");

        Author author1 = new Author("Tan Ah Teck", "ahTeck@somewhere.com", 'M');
        System.out.println("Автор 1 создан:");
        System.out.println(author1);

        System.out.println("\nТестируем методы:");
        System.out.println("Имя: " + author1.getName());
        System.out.println("Email: " + author1.getEmail());
        System.out.println("Пол: " + author1.getGender());

        author1.setEmail("newEmail@example.com");
        System.out.println("\nПосле изменения email:");
        System.out.println(author1);


        Author author2 = new Author("Sue Grant", "sueGrant@somewhere.com", 'F');
        System.out.println("\nАвтор 2 создан:");
        System.out.println(author2);


        Author author3 = new Author("Unknown Writer", "writer@mail.com", 'U');
        System.out.println("\nАвтор 3 создан:");
        System.out.println(author3);
    }
}