package lr5.task5;

// Класс с закрытым полем, значение которого не превышает 100
public class LimitedNumber {
    private int value;

    public LimitedNumber() {
        setValue();
    }

    public LimitedNumber(int value) {
        setValue(value);
    }

    // без аргументов поле получает нулевое значение
    public void setValue() {
        value = 0;
    }

    public void setValue(int value) {
        if (value > 100) {
            this.value = 100;
        } else {
            this.value = value;
        }
    }

    public int getValue() {
        return value;
    }
}
