package lr2;

import java.util.Scanner;

// Число делится на 4 и не меньше 10
public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите целое число:");
        int number = in.nextInt();
        if (number % 4 == 0 && number >= 10) {
            System.out.println("Число " + number + " удовлетворяет критериям");
        } else {
            System.out.println("Число " + number + " не удовлетворяет критериям");
        }
        in.close();
    }
}
