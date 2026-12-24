package timus.task_2012;

import java.util.Scanner;

// 2012. Про Гришу Н.: за 4 оставшихся часа по 45 минут можно решить 5 задач
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int f = in.nextInt();
        int canSolve = 4 * 60 / 45;
        System.out.println(f + canSolve >= 12 ? "YES" : "NO");
    }
}
