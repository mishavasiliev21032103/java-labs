package lr7.task4;

// Третий класс цепочки: добавлено целочисленное поле
public class Third extends Second {
    public int number;

    Third(char symbol, String text, int number) {
        super(symbol, text);
        this.number = number;
    }

    Third(Third other) {
        super(other);
        this.number = other.number;
    }
}
