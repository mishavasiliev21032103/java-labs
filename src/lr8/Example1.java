package lr8;

import java.io.File;

// Пример 1. Создание файлов и папок
public class Example1 {
    public static void main(String[] args) {
        try {
            // создание файла в текущей папке (в корне проекта)
            File f1 = new File("MyFile1.txt");
            f1.createNewFile();
            if (f1.exists()) {
                System.out.println("Создан!!!!");
                System.out.println("Полный путь 1: " + f1.getAbsolutePath());
            }

            // создание файла в папке files
            new File("files").mkdirs();
            File f2 = new File("files", "Empty.txt");
            f2.createNewFile();
            System.out.println("Полный путь 2: " + f2.getAbsolutePath());

            // создание нескольких вложенных папок
            File f3 = new File("files/Papka1/Papka2/Papka3");
            f3.mkdirs();
            System.out.println("Полный путь 3: " + f3.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("Ошибка!!! " + e);
        }
    }
}
