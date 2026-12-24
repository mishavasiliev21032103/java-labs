package lr8;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

// Пример 5. Запись строк в файл в формате UTF-8 и чтение из него
public class Example5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите имя файла => ");
        String fname = sc.nextLine();
        try {
            File f1 = new File(fname);
            f1.createNewFile();
            System.out.println("Полный путь файла: " + f1.getAbsolutePath());
            System.out.println("Введите количество строк для записи в файл => ");
            int n = sc.nextInt();
            DataOutputStream dOut = new DataOutputStream(new FileOutputStream(f1));
            sc.nextLine(); // очистка буфера
            for (int i = 0; i < n; i++) {
                System.out.println("Введите строку для записи в файл => ");
                String s = sc.nextLine();
                dOut.writeUTF(s);
            }
            dOut.flush();
            dOut.close();

            // чтение данных из файла
            System.out.println("Содержимое файла:");
            DataInputStream dIn = new DataInputStream(new FileInputStream(f1));
            try {
                while (true) {
                    System.out.println(dIn.readUTF());
                }
            } catch (EOFException e) {
                // строки в файле закончились
            }
            dIn.close();
        } catch (IOException e) {
            System.out.println("Ошибка: " + e);
        }
    }
}
