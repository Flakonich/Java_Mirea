package ru.mirea.stolbikov;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Задание 1: Времена года ===");
        Season favSeason = Season.SUMMER;
        System.out.println("Любимое время года: " + favSeason);
        System.out.println("Средняя температура: " + favSeason.getAvgTemp() + "°C");
        System.out.println("Описание: " + favSeason.getDescription());
        Season.printSeason(favSeason);

        System.out.println("\nВсе времена года:");
        for (Season season : Season.values()) {
            System.out.println(season + ": средняя температура " + season.getAvgTemp() + "°C, " + season.getDescription());
        }

        System.out.println("\n=== Задание 2: Ателье ===");
        Clothes[] clothes = {
                new TShirt(Size.M, 1500, "красный"),
                new Pants(Size.L, 3000, "синий"),
                new Skirt(Size.S, 2500, "черный"),
                new Tie(Size.XS, 800, "зеленый")
        };

        Atelier atelier = new Atelier();
        atelier.dressWomen(clothes);
        atelier.dressMan(clothes);

        System.out.println("\n=== Задание 4: Компьютер ===");
        Processor proc = new Processor("Intel i7", 3.4);
        Memory mem = new Memory(16, "DDR4");
        Monitor monitor = new Monitor(27.0, "2560x1440");
        Computer comp = new Computer("Dell", proc, mem, monitor);
        System.out.println(comp);
    }
}
