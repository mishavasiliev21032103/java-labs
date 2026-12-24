package lr1;

import java.util.Scanner;

// Задача 4. Количество дней в месяце
public class Example9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите название месяца:");
        String month = in.nextLine();
        System.out.println("Введите количество дней в этом месяце:");
        int days = in.nextInt();
        System.out.println("Месяц " + month + " содержит дней: " + days);
        in.close();
    }
}
