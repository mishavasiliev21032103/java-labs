package lr7.task4;

public class Main {

    static void print(String name, Third object) {
        System.out.println(name + ": " + object.symbol + ", " + object.text + ", " + object.number);
    }

    public static void main(String[] args) {
        First first = new First('A');
        First firstCopy = new First(first);
        System.out.println("Копия First: " + firstCopy.symbol);

        Second second = new Second('B', "второй");
        Second secondCopy = new Second(second);
        System.out.println("Копия Second: " + secondCopy.symbol + ", " + secondCopy.text);

        Third third = new Third('C', "третий", 3);
        Third thirdCopy = new Third(third);
        print("Оригинал Third", third);
        print("Копия Third", thirdCopy);

        // изменение оригинала не влияет на копию
        third.number = 100;
        third.text = "изменён";
        System.out.println("После изменения оригинала:");
        print("Оригинал Third", third);
        print("Копия Third", thirdCopy);
    }
}
