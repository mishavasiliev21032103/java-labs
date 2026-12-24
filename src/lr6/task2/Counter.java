package lr6.task2;

// Класс со статическим счётчиком
public class Counter {
    private static int count = 0;

    static void showAndIncrease() {
        System.out.println("Значение поля: " + count);
        count++;
    }
}
