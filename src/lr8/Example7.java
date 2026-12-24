package lr8;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Пример 7. Построчное чтение и запись с буфером в 1 килобайт
public class Example7 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = null;
        BufferedWriter out = null;
        try {
            // кодировка не указана, поэтому используется кодировка по умолчанию
            br = new BufferedReader(new FileReader("files/MyFile1.txt"), 1024);
            out = new BufferedWriter(new FileWriter("files/MyFile3.txt"));
            int lineCount = 0; // счётчик строк
            String s;
            while ((s = br.readLine()) != null) {
                lineCount++;
                System.out.println(lineCount + ": " + s);
                out.write(s);
                out.newLine(); // переход на новую строку
            }
        } catch (IOException e) {
            System.out.println("Ошибка !!!!!!!! " + e);
        } finally {
            if (br != null) {
                br.close();
            }
            if (out != null) {
                out.flush();
                out.close();
            }
        }
    }
}
