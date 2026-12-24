package lr7.task2;

// Суперкласс с приватным текстовым полем
public class SuperClass {
    private String text;

    SuperClass(String text) {
        this.text = text;
    }

    public void setValue(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    // длина текстовой строки
    public int getLength() {
        return text.length();
    }
}
