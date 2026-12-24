package timus.task_1785;

import java.util.Scanner;

// 1785. Трудности локализации
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        String word;
        if (n < 5) {
            word = "few";
        } else if (n < 10) {
            word = "several";
        } else if (n < 20) {
            word = "pack";
        } else if (n < 50) {
            word = "lots";
        } else if (n < 100) {
            word = "horde";
        } else if (n < 250) {
            word = "throng";
        } else if (n < 500) {
            word = "swarm";
        } else if (n < 1000) {
            word = "zounds";
        } else {
            word = "legion";
        }
        System.out.println(word);
    }
}
