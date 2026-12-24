package lr8;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

// Задание 2. Из файла с двумя строками и пятью числами double
// переписать вторую строку и положительные числа
public class Task2 {

    static final String SOURCE = "files/task2_source.dat";
    static final String RESULT = "files/task2_result.dat";
    static final int NUMBERS_COUNT = 5;

    // создаёт исходный файл
    static void createSource() throws IOException {
        double[] numbers = {3.5, -1.25, 0, 7.75, -10};
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(SOURCE))) {
            out.writeUTF("Первая строка");
            out.writeUTF("Вторая строка");
            for (double number : numbers) {
                out.writeDouble(number);
            }
        }
    }

    // переписывает данные, соответствующие условию
    static void copyData() throws IOException {
        try (DataInputStream in = new DataInputStream(new FileInputStream(SOURCE));
             DataOutputStream out = new DataOutputStream(new FileOutputStream(RESULT))) {
            System.out.println("Исходный файл:");
            String first = in.readUTF(); // первую строку читаем, но не записываем
            String second = in.readUTF();
            System.out.println(first);
            System.out.println(second);
            out.writeUTF(second);
            for (int i = 0; i < NUMBERS_COUNT; i++) {
                double number = in.readDouble();
                System.out.println(number);
                if (number > 0) {
                    out.writeDouble(number);
                }
            }
        }
    }

    // читает результирующий файл для проверки
    static void printResult() throws IOException {
        try (DataInputStream in = new DataInputStream(new FileInputStream(RESULT))) {
            System.out.println("Результирующий файл:");
            System.out.println(in.readUTF());
            while (in.available() > 0) { // пока в файле есть непрочитанные байты
                System.out.println(in.readDouble());
            }
        }
    }

    public static void main(String[] args) {
        try {
            new File("files").mkdirs();
            createSource();
            copyData();
            printResult();
        } catch (IOException e) {
            System.out.println("Ошибка: " + e);
        }
    }
}
