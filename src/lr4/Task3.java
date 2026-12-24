package lr4;

// Двумерный массив: прямоугольник из цифр 2
public class Task3 {
    public static void main(String[] args) {
        int[][] numbers = new int[6][12];
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                numbers[i][j] = 2;
            }
        }
        for (int[] row : numbers) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
