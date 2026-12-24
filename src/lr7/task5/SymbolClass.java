package lr7.task5;

// Второй подкласс: защищённое символьное поле
public class SymbolClass extends SuperClass {
    protected char symbol;

    SymbolClass(String text, char symbol) {
        super(text);
        this.symbol = symbol;
    }

    @Override
    public void show() {
        System.out.println("Класс SymbolClass: text = " + getText() + ", symbol = " + symbol);
    }
}
