package ru.сourses.main;

import ru.сourses.reflection.Cat;
import ru.сourses.reflection.Dog;
import ru.сourses.reflection.ObjectNullifier;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        testCat();

        System.out.println();

        testDog();
    }

    public static void testCat() {
        System.out.println("=== Тест с классом Cat ===");

        List<String> friends = new ArrayList<>(Arrays.asList("Anton", "Oleg", "Igor"));
        Cat cat = new Cat("Vasya", 10, friends);

        System.out.println("До обнуления:");
        System.out.println(cat);

        ObjectNullifier.nullifyObject(cat);

        System.out.println("\nПосле обнуления:");
        System.out.println(cat);
    }

    public static void testDog() {
        System.out.println("=== Тест с классом Dog ===");

        List<String> toys = new ArrayList<>(Arrays.asList("Ball", "Bone", "Frisbee"));
        Dog dog = new Dog("Rex", 15, toys, "John");

        System.out.println("До обнуления:");
        System.out.println(dog);

        ObjectNullifier.nullifyObject(dog);

        System.out.println("\nПосле обнуления:");
        System.out.println(dog);
    }
}