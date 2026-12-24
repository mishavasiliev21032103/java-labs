package lr3;

// Символьный массив: буквы "через одну", начиная с 'a'
public class Task7 {
    public static void main(String[] args) {
        int size = 10;
        char[] letters = new char[size];
        for (int i = 0; i < letters.length; i++) {
            // код символа увеличивается на 2, поэтому каждая вторая буква пропускается
            letters[i] = (char) ('a' + 2 * i);
        }
        System.out.print("Прямой порядок:   ");
        for (int i = 0; i < letters.length; i++) {
            System.out.print(letters[i] + " ");
        }
        System.out.println();
        System.out.print("Обратный порядок: ");
        for (int i = letters.length - 1; i >= 0; i--) {
            System.out.print(letters[i] + " ");
        }
        System.out.println();
    }
}
