package ru.сourses.main;

import java.util.stream.Stream;
import ru.сourses.collection.StreamToString;

public class Main {

    public static void main(String[] args) {
        Stream<String> words = Stream.of("Привет", "как", "дела", "у", "тебя", "?");

        String result = StreamToString.getStringFromStream(words);

        System.out.println("Результат: " + result);
    }
}
