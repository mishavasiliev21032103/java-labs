package lr3;

import java.util.Arrays;
import java.util.Random;

// Сортировка массива по убыванию методом пузырька
public class Task10 {
    public static void main(String[] args) {
        int[] nums = new int[10];
        Random random = new Random();
        for (int i = 0; i < nums.length; i++) {
            nums[i] = random.nextInt(100);
        }
        System.out.println("До сортировки:    " + Arrays.toString(nums));

        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = 0; j < nums.length - 1 - i; j++) {
                // если левый элемент меньше правого, меняем их местами
                if (nums[j] < nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
        System.out.println("После сортировки: " + Arrays.toString(nums));
    }
}
