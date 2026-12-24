package lr1;

import java.time.Year;
import java.util.Scanner;

// Задача 6. Имя и возраст по году рождения
public class Example11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите имя:");
        String name = in.nextLine();
        System.out.println("Введите год рождения:");
        int birthYear = in.nextInt();
        int age = Year.now().getValue() - birthYear;
        System.out.println("Имя: " + name + ", возраст: " + age);
        in.close();
    }
}
