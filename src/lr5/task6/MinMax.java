package lr5.task6;

// Класс хранит наибольшее и наименьшее из переданных значений
public class MinMax {
    private int max;
    private int min;

    public MinMax(int a) {
        // у нового объекта ещё нет значений, поэтому начинаем с аргумента
        max = a;
        min = a;
    }

    public MinMax(int a, int b) {
        this(a);
        setValues(b);
    }

    // сравниваем аргумент с текущими значениями полей
    public void setValues(int a) {
        max = Math.max(max, a);
        min = Math.min(min, a);
    }

    public void setValues(int a, int b) {
        setValues(a);
        setValues(b);
    }

    public void print() {
        System.out.println("max = " + max + ", min = " + min);
    }
}
