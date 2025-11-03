public class Task5 {
    public static void main(String[] args) {
        System.out.println("Аргументы командной строки:");

        for (int i = 0; i < args.length; i++) {
            System.out.println("Аргумент " + (i + 1) + ": " + args[i]);
        }

        if (args.length == 0) {
            System.out.println("Аргументы командной строки не переданы.");
            System.out.println("Чтобы передать аргументы, запустите из командной строки:");
            System.out.println("java Task5 аргумент1 аргумент2 ...");
        }
    }
}