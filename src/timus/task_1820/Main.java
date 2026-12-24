package timus.task_1820;

import java.util.Scanner;

// 1820. Уральские бифштексы: нужно обжарить 2n сторон, за минуту не больше k
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.nextInt();
        // деление с округлением вверх, но не меньше двух минут на бифштекс
        int minutes = (2 * n + k - 1) / k;
        System.out.println(Math.max(2, minutes));
    }
}
