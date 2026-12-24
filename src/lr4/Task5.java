package lr4;

import java.util.Random;

// Строки и столбцы двумерного массива меняются местами
public class Task5 {

    static void print(int[][] array) {
        for (int[] row : array) {
            for (int value : row) {
                System.out.printf("%4d", value);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] source = new int[3][5];
        Random random = new Random();
        for (int i = 0; i < source.length; i++) {
            for (int j = 0; j < source[i].length; j++) {
                source[i][j] = random.nextInt(100);
            }
        }
        System.out.println("Исходный массив:");
        print(source);

        // в новом массиве строк столько, сколько столбцов было в исходном
        int[][] result = new int[source[0].length][source.length];
        for (int i = 0; i < source.length; i++) {
            for (int j = 0; j < source[i].length; j++) {
                result[j][i] = source[i][j];
            }
        }
        System.out.println("После замены строк и столбцов:");
        print(result);
    }
}
