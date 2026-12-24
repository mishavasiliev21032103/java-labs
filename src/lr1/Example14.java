package lr1;

import java.util.Scanner;

// Задача 9. Соседние числа и квадрат их суммы
public class Example14 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите число:");
        int number = in.nextInt();
        int previous = number - 1;
        int next = number + 1;
        int sum = previous + number + next;
        System.out.println(previous + " " + number + " " + next + " " + sum * sum);
        in.close();
    }
}
