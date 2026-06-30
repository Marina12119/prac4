public class ArrayStatistics {
    public static void main(String[] args) {
        // I. Создание массива из 5 целых чисел
        int[] numbers = {10, 25, 7, 42, 18};

        // II. Вывод всех элементов массива
        System.out.println("--- Элементы массива ---");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println("\n"); // Перенос строки для читаемости

        // Переменные для хранения статистики
        int sum = 0;
        int max = numbers[0]; // Начинаем поиск максимума с первого элемента
        boolean hasFortyTwo = false; // Флаг для поиска числа 42

        // Один цикл for для обработки всех условий задачи
        for (int i = 0; i < numbers.length; i++) {
            // III. Подсчёт суммы
            sum += numbers[i];

            // IV. Поиск максимального значения
            if (numbers[i] > max) {
                max = numbers[i];
            }

            // Дополнительно: Проверка на наличие числа 42
            if (numbers[i] == 42) {
                hasFortyTwo = true;
            }
        }

        // Вывод результатов на экран
        System.out.println("--- Базовая статистика ---");
        System.out.println("Сумма всех элементов: " + sum);
        System.out.println("Максимальное значение: " + max);
        
        System.out.println("\n--- Дополнительная проверка ---");
        if (hasFortyTwo) {
            System.out.println("Число 42 найдено в массиве!");
        } else {
            System.out.println("Числа 42 в массиве нет.");
        }
    }
}