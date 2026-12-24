package lr5.task6;

public class Main {
    public static void main(String[] args) {
        MinMax values = new MinMax(5, 10);
        System.out.print("new MinMax(5, 10): ");
        values.print();
        values.setValues(7);
        System.out.print("setValues(7):      ");
        values.print();
        values.setValues(20);
        System.out.print("setValues(20):     ");
        values.print();
        values.setValues(-3, 15);
        System.out.print("setValues(-3, 15): ");
        values.print();
    }
}
