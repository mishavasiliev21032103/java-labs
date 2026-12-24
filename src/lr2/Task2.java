package lr2;

import java.util.Scanner;

// Остаток от деления на 5 равен 2, остаток от деления на 7 равен 1
public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите целое число:");
        int number = in.nextInt();
        // && - логическое "и": должны выполняться оба условия
        if (number % 5 == 2 && number % 7 == 1) {
            System.out.println("Число " + number + " удовлетворяет критериям");
        } else {
            System.out.println("Число " + number + " не удовлетворяет критериям");
        }
        in.close();
    }
}
