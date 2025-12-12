package ru.mirea.stolbikov;

public enum Season {
    WINTER("Холодное время года", -10),
    SPRING("Холодное время года", 10),
    SUMMER("Теплое время года", 25),
    AUTUMN("Холодное время года", 5);

    private final String description;
    private final int avgTemp;

    Season(String description, int avgTemp) {
        this.description = description;
        this.avgTemp = avgTemp;
    }

    public int getAvgTemp() {
        return avgTemp;
    }

    public String getDescription() {
        return description;
    }

    public static void printSeason(Season season) {
        switch(season) {
            case SUMMER: System.out.println("Я люблю лето"); break;
            case WINTER: System.out.println("Я люблю зиму"); break;
            case SPRING: System.out.println("Я люблю весну"); break;
            case AUTUMN: System.out.println("Я люблю осень"); break;
        }
    }
}