package lr7.task1;

// Подкласс с ещё одним приватным текстовым полем
public class SubClass extends SuperClass {
    private String text2;

    SubClass(String text) {
        this(text, "не задано");
    }

    SubClass(String text1, String text2) {
        super(text1); // конструктор суперкласса вызывается первым
        this.text2 = text2;
    }

    @Override
    public String toString() {
        return "Класс SubClass, text1 = " + getText1() + ", text2 = " + text2;
    }
}
