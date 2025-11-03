public class Task3 {
    public static void main(String[] args) {
        int[] numbers = {5, 10, 15, 20, 25, 30};
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        double average = (double) sum / numbers.length;

        System.out.println("Массив чисел:");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println("\nСумма элементов: " + sum);
        System.out.println("Среднее арифметическое: " + average);
    }
}
