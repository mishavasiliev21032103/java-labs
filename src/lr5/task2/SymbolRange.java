package lr5.task2;

// Класс с двумя символьными полями
public class SymbolRange {
    char first;
    char second;

    // выводит все символы между значениями полей включительно
    // и возвращает их количество
    int printRange() {
        // поля могут быть заданы в любом порядке
        int from = Math.min(first, second);
        int to = Math.max(first, second);
        for (int code = from; code <= to; code++) {
            System.out.print((char) code + " ");
        }
        System.out.println();
        return to - from + 1;
    }
}
