package ru.сourses.sauce;

public class SauceTest {
    public static void main(String[] args) {

        Sauce sauce1 = new Sauce("Табаско", Spiciness.VERY_SPICY);
        Sauce sauce2 = new Sauce("Кетчуп", Spiciness.NOT_SPICY);
        Sauce sauce3 = new Sauce("Сырный", Spiciness.SPICY);

        System.out.println("Соус 1: " + sauce1);
        System.out.println("Соус 2: " + sauce2);
        System.out.println("Соус 3: " + sauce3);

        try {
            Sauce sauce4 = new Sauce("Майонез", null);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
