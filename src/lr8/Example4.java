package lr8;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

// Пример 4. Запись вещественных чисел в файл и копирование в другой файл
public class Example4 {
    public static void main(String[] args) {
        try {
            new File("files/My").mkdirs();
            // создание исходного файла numIsh.txt и запись в него чисел типа float
            File f1 = new File("files/My/numIsh.txt");
            f1.createNewFile();
            Scanner sc = new Scanner(System.in);
            DataOutputStream wr = new DataOutputStream(new FileOutputStream(f1.getAbsolutePath()));
            System.out.println("Сколько вещественных чисел записать в файл?");
            int count = sc.nextInt();
            System.out.println("Введите числа:");
            for (int i = 0; i < count; i++) {
                wr.writeFloat(sc.nextFloat());
            }
            wr.flush();
            wr.close();

            // создание файла numRez.txt и переписывание в него чисел из numIsh.txt
            File f2 = new File("files/My/numRez.txt");
            f2.createNewFile();
            DataInputStream rd = new DataInputStream(new FileInputStream(f1.getAbsolutePath()));
            wr = new DataOutputStream(new FileOutputStream(f2.getAbsolutePath()));
            try {
                while (true) {
                    float number = rd.readFloat();
                    wr.writeFloat(number);
                    System.out.println(" Число " + number);
                }
            } catch (EOFException e) {
                // числа в файле закончились
            }
            wr.flush();
            wr.close();
            rd.close();
        } catch (IOException e) {
            System.out.println("Ошибка: " + e);
        }
    }
}
