package lr7.task3;

// Первый класс цепочки: целочисленное поле
public class First {
    public int number;

    First(int number) {
        this.number = number;
    }

    public void setValues(int number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "Класс First: number = " + number;
    }
}
