package lr7.task3;

// Третий класс цепочки: добавлено текстовое поле
public class Third extends Second {
    public String text;

    Third(int number, char symbol, String text) {
        super(number, symbol);
        this.text = text;
    }

    public void setValues(int number, char symbol, String text) {
        setValues(number, symbol);
        this.text = text;
    }

    @Override
    public String toString() {
        return "Класс Third: number = " + number + ", symbol = " + symbol + ", text = " + text;
    }
}
