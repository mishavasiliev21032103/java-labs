package lr2;

import java.util.Scanner;

// Число попадает в диапазон от 5 до 10 включительно
public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите число:");
        int number = in.nextInt();
        if (number >= 5 && number <= 10) {
            System.out.println("Число " + number + " попадает в диапазон от 5 до 10");
        } else {
            System.out.println("Число " + number + " не попадает в диапазон от 5 до 10");
        }
        in.close();
    }
}
