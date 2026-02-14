package ru.сourses.main;

import java.util.List;
import ru.сourses.collection.BubbleSort;

public class Main {

    public static void main(String[] args) {
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("Исходный массив:");
        BubbleSort.printArray(numbers);

        BubbleSort.bubbleSort(numbers);

        System.out.println("Отсортированный массив:");
        BubbleSort.printArray(numbers);
    }
}
