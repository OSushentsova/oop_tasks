package ru.сourses.main;

import java.util.ArrayList;
import ru.сourses.collection.ListPrinter;

public class Main {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(25);
        numbers.add(37);
        numbers.add(42);
        numbers.add(58);

        System.out.println("Вывод списка:");
        ListPrinter.printList(numbers);
    }
}
