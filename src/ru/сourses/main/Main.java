package ru.сourses.main;

import java.util.ArrayList;
import ru.сourses.collection.ArrayReverse;

public class Main {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = ArrayReverse.createArrayList(8);

        System.out.println("Исходный список:");
        ArrayReverse.printArrayList(numbers);

        ArrayReverse.reverse(numbers);

        System.out.println("После реверса:");
        ArrayReverse.printArrayList(numbers);
    }
}
