package lr5.task3;

// Класс с двумя целочисленными полями и тремя конструкторами
public class Numbers {
    int a;
    int b;

    Numbers() {
        this(0, 0); // вызов конструктора с двумя аргументами
    }

    Numbers(int a) {
        this(a, 0);
    }

    Numbers(int a, int b) {
        this.a = a;
        this.b = b;
    }

    void print() {
        System.out.println("a = " + a + ", b = " + b);
    }
}
