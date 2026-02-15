package ru.сourses.reflection;

import java.util.List;

public class Dog {
    private static String breed = "Labrador";
    public String nickname;
    private int weight;
    private List<String> toys;
    private String ownerName;

    public Dog(String nickname, int weight, List<String> toys, String ownerName) {
        this.nickname = nickname;
        this.weight = weight;
        this.toys = toys;
        this.ownerName = ownerName;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "nickname='" + nickname + '\'' +
                ", weight=" + weight +
                ", toys=" + toys +
                ", ownerName='" + ownerName + '\'' +
                '}';
    }
}