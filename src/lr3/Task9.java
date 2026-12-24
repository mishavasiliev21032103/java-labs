package lr3;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

// Минимальный элемент массива и индексы всех таких элементов
public class Task9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите размер массива:");
        int size = in.nextInt();
        if (size < 1) {
            System.out.println("Размер массива должен быть больше нуля");
            in.close();
            return;
        }
        int[] nums = new int[size];
        Random random = new Random();
        for (int i = 0; i < nums.length; i++) {
            // небольшой диапазон, чтобы минимумы чаще повторялись
            nums[i] = random.nextInt(10);
        }
        System.out.println("Массив: " + Arrays.toString(nums));

        int min = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < min) {
                min = nums[i];
            }
        }
        System.out.println("Минимальное значение: " + min);

        // второй проход находит все элементы, равные минимальному
        System.out.print("Индексы: ");
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == min) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        in.close();
    }
}
