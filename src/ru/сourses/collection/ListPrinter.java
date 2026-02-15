package ru.сourses.collection;

import java.util.ArrayList;

public class ListPrinter {
    public static void printList(ArrayList<Integer> list) {
        list.forEach(item -> System.out.println(item));
    }
}
