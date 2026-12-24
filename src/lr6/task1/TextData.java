package lr6.task1;

// Класс с символьным и текстовым полями и перегруженным методом setValue
public class TextData {
    char symbol;
    String text;

    void setValue(char symbol) {
        this.symbol = symbol;
    }

    void setValue(String text) {
        this.text = text;
    }

    void setValue(char[] symbols) {
        if (symbols.length == 1) {
            symbol = symbols[0];
        } else {
            text = new String(symbols);
        }
    }

    void print() {
        System.out.println("Символ: " + symbol + ", текст: " + text);
    }
}
