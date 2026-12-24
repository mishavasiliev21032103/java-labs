package timus.task_1068;

import java.util.Scanner;

// 1068. Сумма целых чисел между 1 и n, где n может быть отрицательным
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int sum = 0;
        for (int i = Math.min(1, n); i <= Math.max(1, n); i++) {
            sum += i;
        }
        System.out.println(sum);
    }
}
