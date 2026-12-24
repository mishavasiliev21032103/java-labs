package lr5.task1;

// Класс с закрытым символьным полем
public class SymbolHolder {
    private char symbol;

    // присваивает значение полю
    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    // возвращает код символа
    public int getCode() {
        return symbol;
    }

    // выводит символ и его код
    public void print() {
        System.out.println("Символ: " + symbol + ", код: " + getCode());
    }
}
