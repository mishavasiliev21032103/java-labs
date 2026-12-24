package lr4;

import java.util.Scanner;

// Дополнительная задача: шифр Цезаря с собственным алфавитом
public class Task10 {

    static final String ALPHABET = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя"
            + "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ"
            + "abcdefghijklmnopqrstuvwxyz"
            + "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
            + "0123456789 .,!?-";

    static String shiftText(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            int index = ALPHABET.indexOf(c);
            if (index == -1) {
                // символа нет в алфавите - оставляем без изменений
                result.append(c);
            } else {
                // floorMod замыкает алфавит в кольцо и работает для отрицательного сдвига
                result.append(ALPHABET.charAt(Math.floorMod(index + (long) shift, ALPHABET.length())));
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите текст для шифрования");
        String text = in.nextLine();
        System.out.println("Введите ключ");
        int key = in.nextInt();
        in.nextLine();

        String encrypted = shiftText(text, key);
        System.out.println("Текст после преобразования: " + encrypted);

        System.out.println("Выполнить обратное преобразование? (y/n)");
        while (true) {
            String answer = in.nextLine().trim();
            if (answer.equals("y")) {
                System.out.println("Исходный текст: " + shiftText(encrypted, -key));
                break;
            } else if (answer.equals("n")) {
                System.out.println("До свидания!");
                break;
            } else {
                System.out.println("Введите корректный ответ");
            }
        }
        in.close();
    }
}
