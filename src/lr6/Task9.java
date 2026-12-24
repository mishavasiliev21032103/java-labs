package lr6;

import java.util.Arrays;

// Элементы массива попарно меняются местами
public class Task9 {

    static void reverse(char[] symbols) {
        // идём только до середины, иначе всё поменяется обратно
        for (int i = 0; i < symbols.length / 2; i++) {
            int pair = symbols.length - 1 - i;
            char temp = symbols[i];
            symbols[i] = symbols[pair];
            symbols[pair] = temp;
        }
    }

    public static void main(String[] args) {
        char[] symbols = {'a', 'b', 'c', 'd', 'e'};
        System.out.println("До:    " + Arrays.toString(symbols));
        reverse(symbols);
        System.out.println("После: " + Arrays.toString(symbols));
    }
}
