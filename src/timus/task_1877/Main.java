package timus.task_1877;

import java.util.Scanner;

// 1877. Велосипедные коды: первый замок висит в ночи с чётными кодами,
// второй - в ночи с нечётными
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int first = Integer.parseInt(in.next());
        int second = Integer.parseInt(in.next());
        if (first % 2 == 0 || second % 2 == 1) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }
}
