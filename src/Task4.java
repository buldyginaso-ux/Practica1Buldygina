import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];

        // Ввод элементов массива
        System.out.println("Введите элементы массива:");
        int i = 0;
        while (i < size) {
            System.out.print("Элемент " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
            i++;
        }

        // Вычисление суммы с помощью do-while
        int sumDoWhile = 0;
        int j = 0;
        do {
            sumDoWhile += numbers[j];
            j++;
        } while (j < numbers.length);

        // Вычисление суммы с помощью while
        int sumWhile = 0;
        int k = 0;
        while (k < numbers.length) {
            sumWhile += numbers[k];
            k++;
        }

        // Поиск максимального и минимального элемента
        int max = numbers[0];
        int min = numbers[0];

        for (int m = 1; m < numbers.length; m++) {
            if (numbers[m] > max) {
                max = numbers[m];
            }
            if (numbers[m] < min) {
                min = numbers[m];
            }
        }

        // Вывод результатов
        System.out.println("\nРезультаты:");
        System.out.println("Сумма (do-while): " + sumDoWhile);
        System.out.println("Сумма (while): " + sumWhile);
        System.out.println("Максимальный элемент: " + max);
        System.out.println("Минимальный элемент: " + min);

        scanner.close();
    }
}