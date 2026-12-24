package lr7.task2;

// Подкласс с открытым целочисленным полем
public class SubClass extends SuperClass {
    public int number;

    SubClass(int number, String text) {
        super(text);
        this.number = number;
    }

    // перегрузка: метод без параметров сбрасывает значения
    public void setValue() {
        super.setValue("");
        number = 0;
    }

    // переопределение метода суперкласса
    @Override
    public void setValue(String text) {
        super.setValue(text);
        System.out.println("(вызван метод подкласса)");
    }

    // перегрузка
    public void setValue(int number) {
        this.number = number;
    }

    // перегрузка
    public void setValue(String text, int number) {
        super.setValue(text);
        this.number = number;
    }

    public void print() {
        System.out.println("текст = \"" + getText() + "\", длина = " + getLength()
                + ", число = " + number);
    }
}
