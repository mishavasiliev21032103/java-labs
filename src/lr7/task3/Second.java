package lr7.task3;

// Второй класс цепочки: добавлено символьное поле
public class Second extends First {
    public char symbol;

    Second(int number, char symbol) {
        super(number);
        this.symbol = symbol;
    }

    public void setValues(int number, char symbol) {
        setValues(number);
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return "Класс Second: number = " + number + ", symbol = " + symbol;
    }
}
