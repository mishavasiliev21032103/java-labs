package timus.task_1264;

import java.util.Scanner;

// 1264. Трудовые будни: для каждого из n элементов нужно m + 1 сравнение
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        System.out.println(n * (m + 1));
    }
}
