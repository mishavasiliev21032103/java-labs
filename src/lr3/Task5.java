package lr3;

import java.util.Scanner;

// Сумма чисел, у которых остаток от деления на 5 равен 2 или остаток от деления на 3 равен 1
public class Task5 {

    static boolean fits(int number) {
        return number % 5 == 2 || number % 3 == 1;
    }

    static void sumFor(int count) {
        int sum = 0;
        int found = 0;
        for (int number = 1; found < count; number++) {
            if (fits(number)) {
                System.out.print(number + " ");
                sum += number;
                found++;
            }
        }
        System.out.println("| сумма = " + sum);
    }

    static void sumWhile(int count) {
        int sum = 0;
        int found = 0;
        int number = 1;
        while (found < count) {
            if (fits(number)) {
                System.out.print(number + " ");
                sum += number;
                found++;
            }
            number++;
        }
        System.out.println("| сумма = " + sum);
    }

    static void sumDoWhile(int count) {
        int sum = 0;
        int found = 0;
        int number = 1;
        do {
            if (fits(number)) {
                System.out.print(number + " ");
                sum += number;
                found++;
            }
            number++;
        } while (found < count);
        System.out.println("| сумма = " + sum);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите количество чисел в сумме:");
        int count = in.nextInt();
        if (count < 1) {
            System.out.println("Количество должно быть больше нуля");
        } else {
            System.out.print("for:      ");
            sumFor(count);
            System.out.print("while:    ");
            sumWhile(count);
            System.out.print("do-while: ");
            sumDoWhile(count);
        }
        in.close();
    }
}
