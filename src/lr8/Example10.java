package lr8;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

// Пример 10. Запись в файл с использованием класса PrintWriter
public class Example10 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = null;
        PrintWriter out = null;
        try {
            br = new BufferedReader(
                    new InputStreamReader(
                            new FileInputStream("files/MyFile1.txt"), "cp1251"));
            out = new PrintWriter("files/MyFile5.txt", "cp1251");
            int lineCount = 0;
            String s;
            while ((s = br.readLine()) != null) {
                lineCount++;
                out.println(lineCount + ": " + s);
            }
            System.out.println("Переписано строк: " + lineCount);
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
