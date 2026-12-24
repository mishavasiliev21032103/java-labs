package timus.task_1910;

import java.util.Scanner;

// 1910. Руины титанов: три подряд идущие секции с максимальной суммой
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] power = new int[n];
        for (int i = 0; i < n; i++) {
            power[i] = in.nextInt();
        }
        int maxSum = 0;
        int middle = 0;
        for (int i = 1; i < n - 1; i++) {
            int sum = power[i - 1] + power[i] + power[i + 1];
            if (sum > maxSum) {
                maxSum = sum;
                middle = i + 1; // в условии секции нумеруются с единицы
            }
        }
        System.out.println(maxSum + " " + middle);
    }
}
