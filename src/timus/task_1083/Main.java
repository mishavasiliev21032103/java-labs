package timus.task_1083;

import java.util.Scanner;

// 1083. Факториалы!!!: множители уменьшаются на k, где k - количество знаков "!"
public class Main {

    static int factorial(int n, int k) {
        int result = 1;
        for (int i = n; i > 0; i -= k) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.next().length();
        System.out.println(factorial(n, k));
    }
}
