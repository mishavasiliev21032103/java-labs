package lr3;

import java.util.Scanner;

// Номер дня недели по названию: версии на if и на switch
public class Task2 {

    // версия на вложенных условных операторах; 0 означает, что такого дня нет
    static int numberByIf(String day) {
        if (day.equals("понедельник")) {
            return 1;
        } else if (day.equals("вторник")) {
            return 2;
        } else if (day.equals("среда")) {
            return 3;
        } else if (day.equals("четверг")) {
            return 4;
        } else if (day.equals("пятница")) {
            return 5;
        } else if (day.equals("суббота")) {
            return 6;
        } else if (day.equals("воскресенье")) {
            return 7;
        } else {
            return 0;
        }
    }

    // версия на операторе выбора switch
    static int numberBySwitch(String day) {
        switch (day) {
            case "понедельник":
                return 1;
            case "вторник":
                return 2;
            case "среда":
                return 3;
            case "четверг":
                return 4;
            case "пятница":
                return 5;
            case "суббота":
                return 6;
            case "воскресенье":
                return 7;
            default:
                return 0;
        }
    }

    static void print(String version, int number) {
        if (number == 0) {
            System.out.println(version + ": такого дня нет");
        } else {
            System.out.println(version + ": порядковый номер дня " + number);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите название дня недели:");
        // лишние пробелы и регистр букв не должны мешать
        String day = in.nextLine().trim().toLowerCase();
        print("if", numberByIf(day));
        print("switch", numberBySwitch(day));
        in.close();
    }
}
