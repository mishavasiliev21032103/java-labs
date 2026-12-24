package lr5.task4;

import java.math.BigDecimal;

// Класс с символьным и целочисленным полями
public class SymbolNumber {
    char symbol;
    int number;

    SymbolNumber(int number, char symbol) {
        this.number = number;
        this.symbol = symbol;
    }

    SymbolNumber(double value) {
        // целая часть - код символа
        symbol = (char) value;
        // BigDecimal нужен, чтобы не потерять сотые: 65.57 * 100 в типе double равно 6556.999...
        BigDecimal fraction = BigDecimal.valueOf(value).remainder(BigDecimal.ONE);
        // сдвигаем запятую на два знака и отбрасываем остальное
        number = fraction.movePointRight(2).intValue();
    }

    void print() {
        System.out.println("Символ: " + symbol + ", число: " + number);
    }
}
