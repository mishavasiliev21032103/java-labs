package lr6;

import java.util.Arrays;

// Среднее значение элементов массива
public class Task8 {

    static double average(int[] numbers) {
        double sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum / numbers.length;
    }

    public static void main(String[] args) {
        int[] numbers = {4, 7, 1, 10};
        System.out.println("Массив: " + Arrays.toString(numbers));
        System.out.println("Среднее значение: " + average(numbers));
    }
}
