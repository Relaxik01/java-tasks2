package org.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SecondTask {

    // Метод для поиска элементов, которые есть только в одном из списков
    public static List<String> findSymmetricDifference(List<String> list1, List<String> list2) {
        List<String> result = new ArrayList<>(); // Сюда складываем ответ

        // ШАГ 1: Ищем элементы из первого списка, которых нет во втором

        // Создаем указатель для первого списка
        Iterator<String> it1 = list1.iterator();

        // Двигаем указатель по первому списку
        while (it1.hasNext()) {
            String item1 = it1.next(); // Получаем текущий элемент

            // Проверяем, есть ли этот элемент во втором списке с помощью "указателя-проверки"
            boolean found = false; // нашли ли мы этот элемент во втором списке
            Iterator<String> checkIt = list2.iterator(); // Свежий указатель на начало второго списка

            while (checkIt.hasNext()) {
                String item2 = checkIt.next();
                if (item1.equals(item2)) { // Сравниваем значения
                    found = true; // Нашли совпадение
                    break;        // Дальше можно не искать
                }
            }

            // Если во втором списке этого элемента нет, добавляем в результат
            if (!found) {
                result.add(item1);
            }
        }

        // ШАГ 2: Ищем элементы из второго списка, которых нет в первом

        // Создаем указатель для второго списка
        Iterator<String> it2 = list2.iterator();

        while (it2.hasNext()) {
            String item2 = it2.next(); // Получаем текущий элемент

            // Проверяем, есть ли он в первом списке
            boolean found = false;
            Iterator<String> checkIt = list1.iterator(); // Свежий указатель на начало первого списка

            while (checkIt.hasNext()) {
                String item1 = checkIt.next();
                if (item2.equals(item1)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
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