package lr3;

import java.util.Scanner;

// Числа Фибоначчи: версии с for, while и do-while
public class Task3 {

    static void printFor(int count) {
        long a = 1, b = 1;
        for (int i = 0; i < count; i++) {
            System.out.print(a + " ");
            long next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }

    static void printWhile(int count) {
        long a = 1, b = 1;
        int i = 0;
        while (i < count) {
            System.out.print(a + " ");
            long next = a + b;
            a = b;
            b = next;
            i++;
        }
        System.out.println();
    }

    // тело do-while выполняется хотя бы раз, поэтому count должен быть не меньше 1
    static void printDoWhile(int count) {
        long a = 1, b = 1;
        int i = 0;
        do {
            System.out.print(a + " ");
            long next = a + b;
            a = b;
            b = next;
            i++;
        } while (i < count);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите количество чисел (от 1 до 92):");
        int count = in.nextInt();
        // 93-е число Фибоначчи уже не помещается в тип long
        if (count < 1 || count > 92) {
            System.out.println("Некорректное количество");
        } else {
            System.out.print("for:      ");
            printFor(count);
            System.out.print("while:    ");
            printWhile(count);
            System.out.print("do-while: ");
            printDoWhile(count);
        }
        in.close();
    }
}
