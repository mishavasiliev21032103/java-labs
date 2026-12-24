package lr6.task3;

// Статические методы с произвольным количеством аргументов.
// Запись int... принимает и отдельные числа, и готовый массив
public class Statistics {

    static int max(int... numbers) {
        int result = numbers[0];
        for (int number : numbers) {
            if (number > result) {
                result = number;
            }
        }
        return result;
    }

    static int min(int... numbers) {
        int result = numbers[0];
        for (int number : numbers) {
            if (number < result) {
                result = number;
            }
        }
        return result;
    }

    static double average(int... numbers) {
        double sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum / numbers.length;
    }
}
