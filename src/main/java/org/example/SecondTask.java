package org.example;

import java.util.ArrayList;
import java.util.List;

public class SecondTask {

    // Метод для поиска элементов, которые есть только в одном из списков
    public static List<String> findSymmetricDifference(List<String> list1, List<String> list2) {
        List<String> result = new ArrayList<>(); // Сюда складываем ответ

        // 1. Ищем элементы из первого списка, которых нет во втором
        for (String item1 : list1) {
            if (!list2.contains(item1)) {
                result.add(item1);
            }
        }

        // 2. Ищем элементы из второго списка, которых нет в первом
        for (String item2 : list2) {
            if (!list1.contains(item2)) {
                result.add(item2);
            }
        }

        return result;
    }

    // main для ручной проверки
    public static void main(String[] args) {
        List<String> list1 = List.of("a", "c", "e");
        List<String> list2 = List.of("b", "c", "f");

        List<String> result = findSymmetricDifference(list1, list2);
        System.out.println("Файлы только на одном компьютере: " + result);
    }
}