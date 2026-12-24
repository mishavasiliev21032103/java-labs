package timus.task_1567;

import java.util.Scanner;

// 1567. SMS-спам: цена символа равна его позиции на кнопке телефона
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String text = in.nextLine();
        String[] buttons = {"abc", "def", "ghi", "jkl", "mno", "pqr", "stu", "vwx", "yz", ".,!", " "};
        int cost = 0;
        for (char c : text.toCharArray()) {
            for (String button : buttons) {
                // если символа нет на кнопке, indexOf вернёт -1 и цена не изменится
                cost += button.indexOf(c) + 1;
            }
        }
        System.out.println(cost);
    }
}
