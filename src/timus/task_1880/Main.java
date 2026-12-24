package timus.task_1880;

import java.util.HashSet;
import java.util.Scanner;

// 1880. Собственные числа Psych Up: пересечение трёх множеств
public class Main {

    static HashSet<Integer> readSet(Scanner in) {
        int n = in.nextInt();
        HashSet<Integer> numbers = new HashSet<>();
        for (int i = 0; i < n; i++) {
            numbers.add(in.nextInt());
        }
        return numbers;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        HashSet<Integer> common = readSet(in);
        common.retainAll(readSet(in)); // оставляет только общие элементы
        common.retainAll(readSet(in));
        System.out.println(common.size());
    }
}
