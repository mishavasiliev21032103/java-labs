package lr7.task4;

// Второй класс цепочки: добавлено текстовое поле
public class Second extends First {
    public String text;

    Second(char symbol, String text) {
        super(symbol);
        this.text = text;
    }

    // Second является наследником First, поэтому его можно передать в super
    Second(Second other) {
        super(other);
        this.text = other.text;
    }
}
