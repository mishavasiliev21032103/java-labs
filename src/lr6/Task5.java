package lr6;

import java.util.Scanner;

// Сумма квадратов натуральных чисел от 1 до n
public class Task5 {

    static long sumOfSquares(int n) {
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += (long) i * i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите натуральное число n (не больше 1000000):");
        int n = in.nextInt();
        if (n < 1 || n > 1000000) {
            System.out.println("Некорректное значение");
        } else {
            System.out.println("Сумма квадратов: " + sumOfSquares(n));
            // проверка по формуле n(n + 1)(2n + 1) / 6
            long check = (long) n * (n + 1) * (2L * n + 1) / 6;
            System.out.println("По формуле:      " + check);
        }
        in.close();
    }
}
