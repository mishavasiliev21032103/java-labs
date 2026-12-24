package timus.task_1293;

import java.util.Scanner;

// 1293. Эния: площадь n панелей a x b, обработка с двух сторон
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int a = in.nextInt();
        int b = in.nextInt();
        System.out.println(2 * n * a * b);
    }
}
