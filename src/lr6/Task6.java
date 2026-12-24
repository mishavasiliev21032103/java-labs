package lr6;

import java.util.Arrays;

// Новый массив из нескольких начальных элементов исходного
public class Task6 {

    static int[] firstElements(int[] source, int count) {
        // если просят больше, чем есть, копируем весь массив
        int size = Math.min(Math.max(count, 0), source.length);
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = source[i];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] source = {3, 8, 1, 9, 5};
        System.out.println("Исходный массив: " + Arrays.toString(source));
        System.out.println("Первые 3: " + Arrays.toString(firstElements(source, 3)));

        int[] copy = firstElements(source, 10);
        System.out.println("Первые 10: " + Arrays.toString(copy));
        // это копия, а не ссылка на тот же самый массив
        System.out.println("Тот же самый объект: " + (copy == source));
    }
}
