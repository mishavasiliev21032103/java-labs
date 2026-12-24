package lr1;

import java.util.Scanner;

// Задача 2. Имя и возраст пользователя
public class Example7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите имя:");
        String name = in.nextLine();
        System.out.println("Введите возраст:");
        int age = in.nextInt();
        System.out.println("Имя: " + name + ", возраст: " + age);
        in.close();
    }
}
