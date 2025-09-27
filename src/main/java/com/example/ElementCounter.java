package com.example;

import java.util.HashMap;
import java.util.Map;

public class ElementCounter {

    /**
     * Возвращает Map, где ключи - уникальные не-null элементы из массива,
     * а значения - количество их появлений.
     *
     * @param <T>   тип элементов в массиве
     * @param array входной массив элементов
     * @return карта с подсчётом элементов, исключая null
     */
    public static <T> Map<T, Integer> countElements(T[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не может быть null");
        }

        Map<T, Integer> countMap = new HashMap<>();
        for (T element : array) {
            if (element != null) {
                countMap.put(element, countMap.getOrDefault(element, 0) + 1);
            }
        }
        return countMap;
    }

    public static void main(String[] args) {
        // Тест 1: Пустой массив (должен вернуть пустую карту)
        Integer[] emptyArray = new Integer[0];
        System.out.println("Тест 1 - Пустой массив: " + countElements(emptyArray));

        // Тест 2: Массив со всеми null (должен вернуть пустую карту)
        String[] allNulls = new String[]{null, null, null};
        System.out.println("Тест 2 - Все null: " + countElements(allNulls));

        // Тест 3: Массив с одним элементом (не-null)
        Double[] singleElement = new Double[]{3.14};
        System.out.println("Тест 3 - Один элемент: " + countElements(singleElement));

        // Тест 4: Массив с дубликатами и null (смешанные, но для String)
        String[] mixedStrings = new String[]{"яблоко", "банан", null, "яблоко", "вишня", null, "банан", "яблоко"};
        System.out.println("Тест 4 - Смешанный с дубликатами и null: " + countElements(mixedStrings));

        // Тест 5: Массив с уникальными элементами, без null
        Integer[] uniqueInts = new Integer[]{1, 2, 3, 4, 5};
        System.out.println("Тест 5 - Уникальные целые числа: " + countElements(uniqueInts));

        // Тест 6: Большой массив с многими дубликатами
        Integer[] largeArray = new Integer[1000];
        for (int i = 0; i < largeArray.length; i++) {
            largeArray[i] = i % 10; // Дубликаты каждые 10 элементов
        }
        largeArray[0] = null; // Добавляем один null
        System.out.println("Тест 6 - Большой массив с дубликатами: " + countElements(largeArray));

        // Тест 7: Массив с кастомными объектами (для проверки generic с equals/hashCode)
        // Предполагаем простой класс для демонстрации
        class Person {
            String name;
            Person(String name) { this.name = name; }
            @Override public boolean equals(Object o) { return o instanceof Person && name.equals(((Person)o).name); }
            @Override public int hashCode() { return name.hashCode(); }
            @Override public String toString() { return name; }
        }
        Person[] people = new Person[]{new Person("Алиса"), new Person("Бен"), null, new Person("Алиса")};
        System.out.println("Тест 7 - Кастомные объекты с дубликатами и null: " + countElements(people));

        // Тест 8: Null-массив (должен бросить исключение)
        try {
            countElements(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Тест 8 - Null-массив: Поймано ожидаемое исключение - " + e.getMessage());
        }
    }
}