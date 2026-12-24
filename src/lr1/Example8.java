package lr1;

import java.util.Scanner;

// Задача 3. Сообщение о сегодняшней дате
public class Example8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите день недели:");
        String dayOfWeek = in.nextLine();
        System.out.println("Введите название месяца:");
        String month = in.nextLine();
        System.out.println("Введите номер дня в месяце:");
        int day = in.nextInt();
        System.out.println("Сегодня: " + dayOfWeek + ", " + day + " " + month);
        in.close();
    }
}
