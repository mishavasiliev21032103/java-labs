package lr7.task2;

public class Main {
    public static void main(String[] args) {
        SuperClass base = new SuperClass("Суперкласс");
        System.out.println(base.getText() + ", длина строки: " + base.getLength());

        SubClass object = new SubClass(1, "Подкласс");
        object.print();
        object.setValue("Java");
        object.print();
        object.setValue(25);
        object.print();
        object.setValue("Наследование", 100);
        object.print();
        object.setValue();
        object.print();
    }
}
