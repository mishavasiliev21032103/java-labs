package lr5.task2;

public class Main {
    public static void main(String[] args) {
        SymbolRange range = new SymbolRange();
        range.first = 'A';
        range.second = 'D';
        int count = range.printRange();
        System.out.println("Выведено символов: " + count);

        range.first = 'z';
        range.second = 'p';
        count = range.printRange();
        System.out.println("Выведено символов: " + count);
    }
}
