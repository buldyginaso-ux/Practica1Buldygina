public class Task7 {

    // Метод для вычисления факториала
    public static long factorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Факториал отрицательного числа не определен");
        }

        long result = 1;

        // Вычисление факториала с помощью цикла for
        for (int i = 1; i <= number; i++) {
            result *= i;
        }

        return result;
    }

    public static void main(String[] args) {
        // Проверка работы метода
        System.out.println("Проверка метода вычисления факториала:");

        for (int i = 0; i <= 10; i++) {
            long fact = factorial(i);
            System.out.println(i + "! = " + fact);
        }

        // Дополнительная проверка
        System.out.println("\nДополнительные проверки:");
        int testNumber = 7;
        System.out.println("Факториал числа " + testNumber + " = " + factorial(testNumber));
    }
}
