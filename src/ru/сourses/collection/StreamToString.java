package ru.сourses.collection;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamToString {
    public static String getStringFromStream(Stream<String> stringStream) {
        return stringStream.collect(Collectors.joining(" "));
    }
}
