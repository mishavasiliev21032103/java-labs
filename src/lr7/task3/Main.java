package lr7.task3;

public class Main {
    public static void main(String[] args) {
        First first = new First(1);
        Second second = new Second(2, 'B');
        Third third = new Third(3, 'C', "третий");
        System.out.println(first);
        System.out.println(second);
        System.out.println(third);

        first.setValues(10);
        second.setValues(20, 'X');
        third.setValues(30, 'Y', "новый текст");
        System.out.println("После присваивания новых значений:");
        System.out.println(first);
        System.out.println(second);
        System.out.println(third);
    }
}
