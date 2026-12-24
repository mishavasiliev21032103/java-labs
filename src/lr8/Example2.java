package lr8;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;

// Пример 2. Чтение байтов из файла, интернет-страницы и массива
public class Example2 {

    // читает данные из потока по одному байту и выводит их
    public static void readAllByByte(InputStream in) throws IOException {
        while (true) {
            int oneByte = in.read(); // читает 1 байт
            if (oneByte != -1) { // -1 означает конец потока
                System.out.print((char) oneByte);
            } else {
                System.out.print("\n" + "end");
                break;
            }
        }
    }

    public static void main(String[] args) {
        try {
            // с потоком связан файл
            InputStream inFile = new FileInputStream("files/MyFile1.txt");
            readAllByByte(inFile);
            System.out.print("\n\n\n");
            inFile.close();

            // с потоком связана интернет-страница
            InputStream inUrl = URI.create("http://google.com").toURL().openStream();
            readAllByByte(inUrl);
            System.out.print("\n\n\n");
            inUrl.close();

            // с потоком связан массив типа byte
            InputStream inArray = new ByteArrayInputStream(new byte[]{7, 9, 3, 7, 4});
            readAllByByte(inArray);
            System.out.print("\n\n\n");
            inArray.close();
        } catch (IOException e) {
            System.out.println("Ошибка: " + e);
        }
    }
}
