package timus.task_1086;

import java.util.Scanner;

// 1086. Криптография: заранее находим первые 15000 простых чисел
public class Main {

    static int[] firstPrimes(int count) {
        int[] primes = new int[count];
        int found = 0;
        for (int number = 2; found < count; number++) {
            boolean isPrime = true;
            // достаточно проверить простые делители не больше корня из числа
            for (int i = 0; i < found && primes[i] * primes[i] <= number; i++) {
                if (number % primes[i] == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                primes[found++] = number;
            }
        }
        return primes;
    }

    public static void main(String[] args) {
        int[] primes = firstPrimes(15000);
        Scanner in = new Scanner(System.in);
        int k = in.nextInt();
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < k; i++) {
            out.append(primes[in.nextInt() - 1]).append('\n');
        }
        System.out.print(out);
    }
}
