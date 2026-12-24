package timus.task_1197;

import java.util.Scanner;

// 1197. Один в поле воин: проверяем все 8 ходов коня
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] dx = {1, 2, 2, 1, -1, -2, -2, -1};
        int[] dy = {2, 1, -1, -2, -2, -1, 1, 2};
        int n = in.nextInt();
        for (int i = 0; i < n; i++) {
            String cell = in.next();
            int x = cell.charAt(0) - 'a';
            int y = cell.charAt(1) - '1';
            int count = 0;
            for (int k = 0; k < 8; k++) {
                int newX = x + dx[k];
                int newY = y + dy[k];
                if (newX >= 0 && newX < 8 && newY >= 0 && newY < 8) {
                    count++;
                }
            }
            System.out.println(count);
        }
    }
}
