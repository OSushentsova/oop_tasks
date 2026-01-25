package ru.сourses.main;

import ru.сourses.birds.Bird;
import ru.сourses.birds.Cuckoo;
import ru.сourses.birds.Parrot;
import ru.сourses.birds.Sparrow;
import ru.сourses.geometry.ClosedPolyLine;
import ru.сourses.geometry.Point;
import ru.сourses.geometry.PolyLine;
import ru.сourses.numbers.Fraction;

public class Main {

    public static void makeBirdsSing(Bird... birds) {
        int birdNumber = 1;

        for (Bird bird : birds) {
            System.out.print("Птица №" + birdNumber + ": ");
            bird.sing();
            birdNumber++;
        }


    }

    public static void main(String[] args) {
        Bird sparrow1 = new Sparrow();
        Bird sparrow2 = new Sparrow();
        Bird sparrow3 = new Sparrow();

        Bird cuckoo1 = new Cuckoo();
        Bird cuckoo2 = new Cuckoo();

        Bird parrot1 = new Parrot("Привет, я попугай Кеша!");
        Bird parrot2 = new Parrot("Каррамба!");
        Bird parrot3 = new Parrot("Таити, Таити... Нас и здесь неплохо кормят!");

        makeBirdsSing(sparrow1, cuckoo1, sparrow2, parrot1, sparrow3, parrot2, cuckoo2, parrot3);

        // 1. Создаем обычную ломаную (незамкнутую)
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 0);
        Point p3 = new Point(3, 3);
        Point p4 = new Point(0, 3);
        Point p5 = new Point(0, 0);

        PolyLine polyLine = new PolyLine(p1, p2, p3, p4);
        System.out.println("\nОбычная ломаная (без замыкания):");
        System.out.println(polyLine.toString());
        System.out.println("Длина: " + polyLine.getLength());
        System.out.println("Проверка isClosed(): " + polyLine.isClosed());

        // 2. Создаем замкнутую ломаную (те же точки, но замкнутая)
        ClosedPolyLine closedPolyLine = new ClosedPolyLine(p1, p2, p3, p4, p5);
        System.out.println("\nЗамкнутая ломаная:");
        System.out.println(closedPolyLine.toString());
        System.out.println("Длина: " + closedPolyLine.getLength());
        System.out.println("Проверка isClosed(): " + closedPolyLine.isClosed());

        Fraction f = new Fraction(3, 4);

        System.out.println("Дробь: " + f);
        System.out.println("intValue: " + f.intValue());
        System.out.println("doubleValue: " + f.doubleValue());
        System.out.println("floatValue: " + f.floatValue());

        // Использование как Number
        Number num = f;
        System.out.println("\nКак Number:");
        System.out.println("intValue: " + num.intValue());
        System.out.println("doubleValue: " + num.doubleValue());

        // Создаем оригинальную точку
        Point original = new Point(5, 10);
        System.out.println("\nОригинал точки: " + original);

        // Клонируем точку
        Point clone = original.clone();
        System.out.println("Клон точки: " + clone);

        // Проверяем equals()
        System.out.println("original.equals(clone): " + original.equals(clone)); // true
        System.out.println("original == clone: " + (original == clone)); // false

        // Проверяем hashCode()
        System.out.println("Хеш-код оригинала: " + original.hashCode());
        System.out.println("Хеш-код клона: " + clone.hashCode());
        System.out.println("Хеш-коды равны: " + (original.hashCode() == clone.hashCode()));
    }
}
