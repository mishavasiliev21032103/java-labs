package lr6;

import java.util.Arrays;

// Массив кодов символов
public class Task7 {

    static int[] getCodes(char[] symbols) {
        int[] codes = new int[symbols.length];
        for (int i = 0; i < symbols.length; i++) {
            codes[i] = symbols[i]; // char автоматически преобразуется в int
        }
        return codes;
    }

    public static void main(String[] args) {
        char[] symbols = {'J', 'a', 'v', 'a', '!'};
        System.out.println("Символы: " + Arrays.toString(symbols));
        System.out.println("Коды:    " + Arrays.toString(getCodes(symbols)));
    }
}
