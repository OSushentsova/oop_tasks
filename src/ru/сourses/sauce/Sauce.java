package ru.сourses.sauce;

enum Spiciness {
    VERY_SPICY("очень острый"),
    SPICY("острый"),
    NOT_SPICY("не острый");

    private String name;

    Spiciness(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }

}

public class Sauce {
    private String name;
    private Spiciness spiciness;
    public Sauce(String name, Spiciness spiciness) {
        if (spiciness == null) throw new IllegalArgumentException("Острота не может быть null");
        this.name = name;
        this.spiciness = spiciness;
    }


    @Override
    public String toString() {
        return name + ": " + spiciness;
    }
}
