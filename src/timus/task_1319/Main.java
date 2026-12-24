package timus.task_1319;

import java.util.Scanner;

// 1319. Отель: заполнение квадрата по диагоналям от правого верхнего угла
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[][] table = new int[n][n];
        int number = 1;
        // на одной диагонали разность (столбец - строка) одинакова
        for (int diff = n - 1; diff >= -(n - 1); diff--) {
            for (int row = 0; row < n; row++) {
                int column = row + diff;
                if (column >= 0 && column < n) {
                    table[row][column] = number++;
                }
            }
        }
        StringBuilder out = new StringBuilder();
        for (int[] row : table) {
            for (int j = 0; j < n; j++) {
                if (j > 0) {
                    out.append(' ');
                }
                out.append(row[j]);
            }
            out.append('\n');
        }
        System.out.print(out);
    }
}
