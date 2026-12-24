package timus.task_1585;

import java.util.Scanner;

// 1585. Пингвины: считаем количество записей каждого вида
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = Integer.parseInt(in.nextLine().trim());
        String[] names = {"Emperor Penguin", "Little Penguin", "Macaroni Penguin"};
        int[] counts = new int[names.length];
        for (int i = 0; i < n; i++) {
            String line = in.nextLine().trim();
            for (int j = 0; j < names.length; j++) {
                if (names[j].equals(line)) {
                    counts[j]++;
                }
            }
        }
        int best = 0;
        for (int j = 1; j < counts.length; j++) {
            if (counts[j] > counts[best]) {
                best = j;
            }
        }
        System.out.println(names[best]);
    }
}
