package lr4;

// Двумерный массив: прямоугольный треугольник
public class Task4 {
    public static void main(String[] args) {
        // количество строк известно, а длина каждой строки задаётся отдельно
        int[][] triangle = new int[8][];
        for (int i = 0; i < triangle.length; i++) {
            triangle[i] = new int[i + 1];
            for (int j = 0; j < triangle[i].length; j++) {
                triangle[i][j] = 2;
            }
        }
        for (int[] row : triangle) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
