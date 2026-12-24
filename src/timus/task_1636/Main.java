package timus.task_1636;

import java.util.Scanner;

// 1636. Штрафное время: вычитаем из времени команды ZZZ по 20 минут за каждую попытку
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int qxx = in.nextInt();
        int zzz = in.nextInt();
        for (int i = 0; i < 10; i++) {
            zzz -= 20 * in.nextInt();
        }
        // при равенстве ZZZ всё равно вторая
        if (zzz >= qxx) {
            System.out.println("No chance.");
        } else {
            System.out.println("Dirty debug :(");
        }
    }
}
