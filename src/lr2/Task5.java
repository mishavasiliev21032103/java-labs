package lr2;

import java.util.Scanner;

// Количество тысяч в числе (четвёртая цифра справа)
public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите целое число:");
        int number = in.nextInt();
        // деление на 1000 отбрасывает три последние цифры,
        // остаток от деления на 10 оставляет одну цифру;
        // Math.abs нужен для отрицательных чисел
        int thousands = Math.abs(number / 1000 % 10);
        System.out.println("Количество тысяч в числе: " + thousands);
        in.close();
    }
}
