package com.github.MariaTimshina;

public class Main {

    public static void main(String[] args) {
        // --- ПУНКТ 1 И 2: Правильный массив ---
        System.out.println("--- Тест 1: Правильные данные ---");
        String[][] goodArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        try {
            int result = processArray(goodArray);
            System.out.println("Сумма элементов: " + result);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // --- ПУНКТ 1: Неверный размер ---
        System.out.println("\n--- Тест 2: Неверный размер массива ---");
        String[][] badSizeArray = new String[3][4];
        try {
            processArray(badSizeArray);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // --- ПУНКТ 2: Неверные данные в ячейке ---
        System.out.println("\n--- Тест 3: Неверные данные в ячейке ---");
        String[][] badDataArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "ошибка", "12"},
                {"13", "14", "15", "16"}
        };
        try {
            processArray(badDataArray);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // --- ПУНКТ 3: ArrayIndexOutOfBoundsException ---
        System.out.println("\n--- Тест 4: ArrayIndexOutOfBoundsException ---");
        try {
            String[] simpleArray = new String[2]; // массив из 2 элементов
            // Пытаемся обратиться к индексу 5 (выход за границы)
            System.out.println(simpleArray[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймано исключение: ArrayIndexOutOfBoundsException");
            System.out.println("Детали: " + e.getMessage());
        }
    }

    // --- МЕТОД, КОТОРЫЙ ВЫПОЛНЯЕТ ПУНКТЫ 1 И 2 ---
    public static int processArray(String[][] array) {
        // Проверка размера
        if (array.length != 4) {
            throw new MyArraySizeException("Неверный размер. Ожидается 4 строки, получено: " + array.length);
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i].length != 4) {
                throw new MyArraySizeException("Неверный размер. Ожидается 4 столбца, получено: " + array[i].length);
            }
        }

        int sum = 0;
        // Суммирование
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(
                            String.format("Неверные данные в ячейке [%d][%d]: '%s'", i, j, array[i][j]),
                            i, j
                    );
                }
            }
        }
        return sum;
    }
}
