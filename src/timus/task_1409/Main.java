package timus.task_1409;

import java.util.Scanner;

// 1409. Два бандита: последнюю банку прострелили оба, поэтому всего банок a + b - 1
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int harry = in.nextInt();
        int larry = in.nextInt();
        int total = harry + larry - 1;
        System.out.println((total - harry) + " " + (total - larry));
    }
}
