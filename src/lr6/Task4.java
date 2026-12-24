package lr6;

import java.util.Scanner;

// Двойной факториал
public class Task4 {

    static long doubleFactorial(int n) {
        long result = 1;
        // множители идут через один: n, n - 2, n - 4, ...
        for (int i = n; i > 1; i -= 2) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите число от 0 до 33:");
        int n = in.nextInt();
        // 34!! уже не помещается в тип long
        if (n < 0 || n > 33) {
            System.out.println("Некорректное значение");
        } else {
            System.out.println(n + "!! = " + doubleFactorial(n));
        }
        in.close();
    }
}
