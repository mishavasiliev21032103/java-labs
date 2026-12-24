package lr7.task5;

// Суперкласс с приватным текстовым полем
public class SuperClass {
    private String text;

    SuperClass(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void show() {
        System.out.println("Класс SuperClass: text = " + text);
    }
}
