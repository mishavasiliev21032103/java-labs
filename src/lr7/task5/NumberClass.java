package lr7.task5;

// Первый подкласс: защищённое целочисленное поле
public class NumberClass extends SuperClass {
    protected int number;

    NumberClass(String text, int number) {
        super(text);
        this.number = number;
    }

    @Override
    public void show() {
        System.out.println("Класс NumberClass: text = " + getText() + ", number = " + number);
    }
}
