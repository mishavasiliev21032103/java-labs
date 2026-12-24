package lr7.task5;

public class Main {
    public static void main(String[] args) {
        SuperClass superObject = new SuperClass("суперкласс");
        NumberClass numberObject = new NumberClass("с числом", 42);
        SymbolClass symbolObject = new SymbolClass("с символом", 'S');
        superObject.show();
        numberObject.show();
        symbolObject.show();

        System.out.println("Вызов через переменную суперкласса:");
        // вызывается метод того класса, чей объект создан, а не того, чья переменная
        SuperClass reference = numberObject;
        reference.show();
        reference = symbolObject;
        reference.show();
    }
}
