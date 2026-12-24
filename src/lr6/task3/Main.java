package lr6.task3;

public class Main {
    public static void main(String[] args) {
        System.out.println("Числа 4, -2, 9, 5");
        System.out.println("Наибольшее: " + Statistics.max(4, -2, 9, 5));
        System.out.println("Наименьшее: " + Statistics.min(4, -2, 9, 5));
        System.out.println("Среднее: " + Statistics.average(4, -2, 9, 5));

        int[] array = {10, 20, 40};
        System.out.println("Массив 10, 20, 40");
        System.out.println("Наибольшее: " + Statistics.max(array));
        System.out.println("Наименьшее: " + Statistics.min(array));
        System.out.println("Среднее: " + Statistics.average(array));
    }
}
