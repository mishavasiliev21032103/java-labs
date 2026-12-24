package lr3;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

// Массив чисел 2, 7, 12, 17... с обработкой некорректного ввода размера
public class Task6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите размер массива:");
        try {
            int size = in.nextInt();
            // при отрицательном размере здесь возникнет NegativeArraySizeException
            int[] numbers = new int[size];
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = 5 * i + 2;
            }
            System.out.println("Массив: " + Arrays.toString(numbers));
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: нужно ввести целое число");
        } catch (NegativeArraySizeException e) {
            System.out.println("Ошибка: размер массива не может быть отрицательным");
        }
        in.close();
    }
}
