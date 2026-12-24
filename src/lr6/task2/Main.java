package lr6.task2;

public class Main {
    public static void main(String[] args) {
        // статический метод вызывается через имя класса, объект не нужен
        for (int i = 0; i < 4; i++) {
            Counter.showAndIncrease();
        }
    }
}
