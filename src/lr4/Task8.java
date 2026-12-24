package lr4;

import java.util.Scanner;

// Шифр Цезаря по кодовой таблице символов
public class Task8 {

    // сдвигает код каждого символа строки на величину shift
    static String shiftText(String text, int shift) {
        char[] chars = text.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            chars[i] = (char) (chars[i] + shift);
        }
        return new String(chars);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите текст для шифрования");
        String text = in.nextLine();
        System.out.println("Введите ключ");
        int key = in.nextInt();
        in.nextLine(); // убираем перевод строки, оставшийся после числа

        String encrypted = shiftText(text, key);
        System.out.println("Текст после преобразования: " + encrypted);

        System.out.println("Выполнить обратное преобразование? (y/n)");
        while (true) {
            String answer = in.nextLine().trim();
            if (answer.equals("y")) {
                // обратное преобразование - сдвиг на тот же ключ в другую сторону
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
