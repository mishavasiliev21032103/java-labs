package timus.task_1787;

import java.util.Scanner;

// 1787. Поворот на МЕГУ: моделируем очередь по минутам
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int k = in.nextInt();
        int n = in.nextInt();
        int cars = 0;
        for (int i = 0; i < n; i++) {
            // машин в пробке не может быть меньше нуля
            cars = Math.max(0, cars + in.nextInt() - k);
        }
        System.out.println(cars);
    }
}
