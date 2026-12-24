package lr8;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;

// Пример 6. Посимвольное чтение из одного файла и запись в другой
public class Example6 {
    public static void main(String[] args) throws IOException {
        Reader in = null;
        Writer out = null;
        try {
            Charset charset = Charset.forName("cp1251");
            in = new FileReader("files/MyFile1.txt", charset); // файл для чтения
            // true разрешает добавление в конец файла
            out = new FileWriter("files/MyFile2.txt", charset, true);
            int oneByte; // переменная, в которую считываются данные
            while ((oneByte = in.read()) != -1) {
                out.append((char) oneByte); // запись с добавлением данных в конец
                System.out.print((char) oneByte);
            }
        } catch (IOException e) {
            System.out.println("Ошибка!!!! " + e);
        } finally {
            if (in != null) {
                in.close();
            }
            if (out != null) {
                out.close();
            }
        }
    }
}
