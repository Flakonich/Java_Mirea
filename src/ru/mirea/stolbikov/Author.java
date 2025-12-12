package ru.mirea.stolbikov;

public class Author {
    private String name;
    private String email;
    private char gender; // 'M', 'F' или 'U'

    public Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;

        if (gender == 'M' || gender == 'F' || gender == 'U') {
            this.gender = gender;
        } else {
            this.gender = 'U'; // По умолчанию неизвестно
        }
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public char getGender() {
        return gender;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        String genderStr;
        switch (gender) {
            case 'M': genderStr = "m"; break;
            case 'F': genderStr = "ms"; break;
            default: genderStr = "u";
        }
        return name + " (" + genderStr + ") at " + email;
    }
}