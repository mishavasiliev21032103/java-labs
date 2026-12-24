package lr4;

// Заполнение двумерного массива "змейкой"
public class Task7 {
    public static void main(String[] args) {
        int[][] snake = new int[9][9];
        int number = 1;
        for (int i = 0; i < snake.length; i++) {
            if (i % 2 == 0) {
                // строки с чётным индексом заполняются слева направо
                for (int j = 0; j < snake[i].length; j++) {
                    snake[i][j] = number++;
                }
            } else {
                // строки с нечётным индексом заполняются справа налево
                for (int j = snake[i].length - 1; j >= 0; j--) {
                    snake[i][j] = number++;
                }
            }
        }
        for (int[] row : snake) {
            for (int value : row) {
                System.out.printf("%4d", value);
            }
            System.out.println();
        }
    }
}
