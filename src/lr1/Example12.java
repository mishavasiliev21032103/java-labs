package lr1;

import java.time.Year;
import java.util.Scanner;

// Задача 7. Год рождения по возрасту
public class Example12 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите возраст, который исполняется в этом году:");
        int age = in.nextInt();
        int birthYear = Year.now().getValue() - age;
        System.out.println("Год рождения: " + birthYear);
        in.close();
    }
}
