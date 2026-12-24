package lr7.task1;

public class Main {
    public static void main(String[] args) {
        System.out.println(new SuperClass("суперкласс"));
        System.out.println(new SubClass("один аргумент"));
        System.out.println(new SubClass("первый", "второй"));
    }
}
