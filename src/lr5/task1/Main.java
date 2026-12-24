package lr5.task1;

public class Main {
    public static void main(String[] args) {
        SymbolHolder holder = new SymbolHolder();
        holder.setSymbol('A');
        System.out.println("Метод вернул код: " + holder.getCode());
        holder.print();
        holder.setSymbol('Я');
        holder.print();
    }
}
