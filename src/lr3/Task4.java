package lr3;

import java.util.Scanner;

// Все целые числа от меньшего до большего: версии с for, while и do-while
public class Task4 {

    static void printFor(int from, int to) {
        for (int i = from; i <= to; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    static void printWhile(int from, int to) {
        int i = from;
        while (i <= to) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();
    }

    static void printDoWhile(int from, int to) {
        int i = from;
        do {
            System.out.print(i + " ");
            i++;
        } while (i <= to);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите первое целое число:");
        int a = in.nextInt();
        System.out.println("Введите второе целое число:");
        int b = in.nextInt();
        int min = Math.min(a, b);
        int max = Math.max(a, b);
        System.out.print("for:      ");
        printFor(min, max);
        System.out.print("while:    ");
        printWhile(min, max);
        System.out.print("do-while: ");
        printDoWhile(min, max);
        in.close();
    }
}
