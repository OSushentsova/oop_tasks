package ru.сourses.reflection;

import java.lang.reflect.Field;

public class ObjectNullifier {

    public static void nullifyObject(Object obj) {
        if (obj == null) {
            return;
        }

        Class<?> objClass = obj.getClass();

        Field[] fields = objClass.getDeclaredFields();

        for (Field field : fields) {

            if (java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                System.out.println("Пропускаем статическое поле: " + field.getName());
                continue;
            }

            if (field.getType().isPrimitive()) {
                System.out.println("Пропускаем примитив: " + field.getName());
                continue;
            }

            field.setAccessible(true);

            try {
                Object value = field.get(obj);

                field.set(obj, null);

                System.out.println("Обнулено поле: " + field.getName() + " (было: " + value + ")");

            } catch (IllegalAccessException e) {
                System.err.println("Не удалось обнулить поле: " + field.getName());
                e.printStackTrace();
            }
        }
    }

    public static boolean isNullified(Object obj) {
        Class<?> objClass = obj.getClass();
        Field[] fields = objClass.getDeclaredFields();

        for (Field field : fields) {
            if (field.getType().isPrimitive() ||
                    java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                continue;
            }

            field.setAccessible(true);
            try {
                if (field.get(obj) != null) {
                    return false;
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return true;
    }
}