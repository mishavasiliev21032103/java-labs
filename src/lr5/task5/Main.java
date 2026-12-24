package lr5.task5;

public class Main {
    public static void main(String[] args) {
        LimitedNumber first = new LimitedNumber();
        System.out.println("Конструктор без аргументов: " + first.getValue());
        LimitedNumber second = new LimitedNumber(250);
        System.out.println("Конструктор с аргументом 250: " + second.getValue());

        first.setValue(42);
        System.out.println("setValue(42): " + first.getValue());
        first.setValue(101);
        System.out.println("setValue(101): " + first.getValue());
        first.setValue();
        System.out.println("setValue(): " + first.getValue());
    }
}
