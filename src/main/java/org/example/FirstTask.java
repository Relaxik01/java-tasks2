package org.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FirstTask {

    // Метод для подсчёта общих элементов в двух списках (через указатели)
    public static int countCommonElements(List<Integer> list1, List<Integer> list2) {
        int count = 0; // Счётчик общих элементов

        // Создаём указатель для первого списка
        Iterator<Integer> it1 = list1.iterator();

        // Внешний цикл: двигаем указатель по первому списку
        while (it1.hasNext()) {
            Integer current1 = it1.next(); // Получаем текущий элемент

            // Создаём указатель для второго списка
            Iterator<Integer> it2 = list2.iterator();

            // Внутренний цикл: двигаем указатель по второму списку
            while (it2.hasNext()) {
                Integer current2 = it2.next(); // Получаем текущий элемент

                // Сравниваем значения.
                if (current1.equals(current2)) {
                    count++;
                    break; // Нашли пару — выходим из внутреннего цикла
                }
            }
        }
        return count;
    }

    // main для ручной проверки
    public static void main(String[] args) {
        // Создаём списки (динамические массивы)
        List<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(3);
        list1.add(5);

        List<Integer> list2 = new ArrayList<>();
        list2.add(2);
        list2.add(3);
        list2.add(5);

        int result = countCommonElements(list1, list2);
        System.out.println("Количество общих элементов: " + result);
    }
}