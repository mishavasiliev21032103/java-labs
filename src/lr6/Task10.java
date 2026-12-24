package lr6;

import java.util.Arrays;

// Массив из наибольшего и наименьшего значений
public class Task10 {

    static int[] maxAndMin(int... numbers) {
        int max = numbers[0];
        int min = numbers[0];
        for (int number : numbers) {
            max = Math.max(max, number);
            min = Math.min(min, number);
        }
        return new int[]{max, min};
    }

    public static void main(String[] args) {
        System.out.println("Числа 12, 5, -7, 30, 8");
        System.out.println("[наибольшее, наименьшее] = "
                + Arrays.toString(maxAndMin(12, 5, -7, 30, 8)));
    }
}
