package org.example;

public class FirstTask {

    // Метод для подсчёта общих элементов в двух списках
    public static int countCommonElements(int[] list1, int[] list2) {
        int count = 0; // Счётчик общих элементов

        // Проходим по каждому элементу первого списка
        for (int i = 0; i < list1.length; i++) {
            // Для каждого элемента первого списка проходим по второму
            for (int j = 0; j < list2.length; j++) {
                // Если нашли одинаковый элемент — увеличиваем счётчик и останавливаем поиск
                if (list1[i] == list2[j]) {
                    count++;
                    break; // Выходим из внутреннего цикла
                }
            }
        }
        return count;
    }

    // main для ручной проверки
    public static void main(String[] args) {
        int[] list1 = {1, 3, 5};
        int[] list2 = {2, 3, 5};

        int result = countCommonElements(list1, list2);
        System.out.println("Количество общих элементов: " + result);
    }
}