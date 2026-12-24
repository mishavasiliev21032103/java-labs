package lr7.task4;

// Первый класс цепочки: символьное поле
public class First {
    public char symbol;

    First(char symbol) {
        this.symbol = symbol;
    }

    // конструктор создания копии
    First(First other) {
        this(other.symbol);
    }
}
