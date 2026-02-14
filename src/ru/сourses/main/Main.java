package ru.сourses.main;

import java.util.List;
import ru.сourses.collection.Swap;

public class Main {

    public static void main(String[] args) {
        Swap simpleSwap = new Swap();
        int N = 8;

        List<Integer> numbers = simpleSwap.createList(N);

        simpleSwap.printList("Исходный список: ", numbers);

        simpleSwap.swapPairs(numbers);

        simpleSwap.printList("После обмена: ", numbers);
    }
}
