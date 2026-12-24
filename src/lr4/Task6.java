package lr4;

import java.util.Random;

// Удаление случайной строки и случайного столбца
public class Task6 {

    static void print(int[][] array) {
        for (int[] row : array) {
            for (int value : row) {
                System.out.printf("%4d", value);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] source = {
                {11, 12, 13, 14, 15},
                {21, 22, 23, 24, 25},
                {31, 32, 33, 34, 35},
                {41, 42, 43, 44, 45}
        };
        System.out.println("Исходный массив:");
        print(source);

        Random random = new Random();
        int deletedRow = random.nextInt(source.length);
        int deletedColumn = random.nextInt(source[0].length);
        System.out.println("Индекс удаляемой строки: " + deletedRow);
        System.out.println("Индекс удаляемого столбца: " + deletedColumn);

        int[][] result = new int[source.length - 1][source[0].length - 1];
        for (int i = 0; i < result.length; i++) {
            // после удалённой строки индексы исходного массива сдвигаются на 1
            int row = i < deletedRow ? i : i + 1;
            for (int j = 0; j < result[i].length; j++) {
                int column = j < deletedColumn ? j : j + 1;
                result[i][j] = source[row][column];
            }
        }
        System.out.println("Новый массив:");
        print(result);
    }
}
