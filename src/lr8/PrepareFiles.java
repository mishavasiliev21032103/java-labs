package lr8;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

// Создаёт исходные файлы для примеров. Запускать первым.
public class PrepareFiles {
    public static void main(String[] args) throws IOException {
        new File("files").mkdirs();
        // файл для примеров 2, 3, 6-10 в кодировке cp1251
        try (PrintWriter out = new PrintWriter("files/MyFile1.txt", "cp1251")) {
            out.println("Первая строка файла");
            out.println("Вторая строка: Java IO");
            out.println("Третья строка 12345");
        }
        // текст А. С. Пушкина для задания 3 в кодировке UTF-8
        try (PrintWriter out = new PrintWriter("files/pushkin.txt", "UTF-8")) {
            out.println("У лукоморья дуб зелёный;");
            out.println("Златая цепь на дубе том:");
            out.println("И днём и ночью кот учёный");
            out.println("Всё ходит по цепи кругом;");
            out.println("Идёт направо — песнь заводит,");
            out.println("Налево — сказку говорит.");
        }
        System.out.println("Исходные файлы созданы в папке " + new File("files").getAbsolutePath());
    }
}
