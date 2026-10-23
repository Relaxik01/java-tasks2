package org.example;

public class ThirdTask {

    // Метод проверяет, атакует ли ладья клетку со слоном
    public static boolean isRookAttacking(String rookPos, String bishopPos) {
        // 1. Превращаем строки типа "a1" в удобные числа
        // 'a' - 'a' = 0, 'b' - 'a' = 1 и т.д.
        int rookX = rookPos.charAt(0) - 'a';
        int rookY = rookPos.charAt(1) - '1';

        int bishopX = bishopPos.charAt(0) - 'a';
        int bishopY = bishopPos.charAt(1) - '1';

        // 2. Ладья атакует, если она на той же вертикали (X) или горизонтали (Y)
        // Или,буквы совпадают или цифры совпадают
        return (rookX == bishopX) || (rookY == bishopY);
    }

    // main для ручной проверки
    public static void main(String[] args) {
        System.out.println("a1 и a8: " + isRookAttacking("a1", "a8")); // true (одна буква a)
        System.out.println("a1 и c3: " + isRookAttacking("a1", "c3")); // false (разные буквы и цифры)
        System.out.println("a1 и h1: " + isRookAttacking("a1", "h1")); // true (одна цифра 1)
    }
}