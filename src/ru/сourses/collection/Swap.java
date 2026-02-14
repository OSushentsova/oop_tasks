package ru.сourses.collection;

import java.util.ArrayList;
import java.util.List;

public class Swap {

    public List<Integer> createList(int N) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= N; i++) {
            list.add(i);
        }
        return list;
    }

    public void swapPairs(List<Integer> list) {
        for (int i = 0; i < list.size() - 1; i += 2) {
            int temp = list.get(i);
            list.set(i, list.get(i + 1));
            list.set(i + 1, temp);
        }
    }

    public void printList(String message, List<Integer> list) {
        System.out.println(message + list);
    }
}