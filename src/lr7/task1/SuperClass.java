package lr7.task1;

// Суперкласс с приватным текстовым полем
public class SuperClass {
    private String text1;

    SuperClass(String text1) {
        this.text1 = text1;
    }

    // подкласс не видит приватное поле напрямую, поэтому нужен метод доступа
    public String getText1() {
        return text1;
    }

    @Override
    public String toString() {
        return "Класс SuperClass, text1 = " + text1;
    }
}
