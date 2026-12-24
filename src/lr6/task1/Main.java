package lr6.task1;

public class Main {
    public static void main(String[] args) {
        TextData data = new TextData();
        data.setValue('A');
        data.setValue("Привет");
        data.print();
        data.setValue(new char[]{'B'});
        data.print();
        data.setValue(new char[]{'J', 'a', 'v', 'a'});
        data.print();
    }
}
