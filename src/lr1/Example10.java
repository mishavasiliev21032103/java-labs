package lr1;

import java.time.Year;
import java.util.Scanner;

// Задача 5. Возраст по году рождения
public class Example10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите год рождения:");
        int birthYear = in.nextInt();
        // текущий год берём из системы, чтобы программа не устаревала
        int age = Year.now().getValue() - birthYear;
        System.out.println("В этом году вам исполняется лет: " + age);
        in.close();
    }
}
