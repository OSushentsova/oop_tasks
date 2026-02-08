package ru.сourses.exceptions;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите числа через пробел:");
        String input = scanner.nextLine();

        double sum = 0.0;
        String[] numbers = input.split(" ");

        for (String num : numbers) {
            try {
                sum += Double.parseDouble(num);
            } catch (NumberFormatException e) {
            }
        }

        System.out.println("Сумма: " + sum);
        scanner.close();
    }
}

