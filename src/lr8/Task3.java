package lr8;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

// Задание 3. Построчно переписать слова, начинающиеся с согласных букв
public class Task3 {

    static final String CONSONANTS = "бвгджзйклмнпрстфхцчшщ";

    static boolean startsWithConsonant(String word) {
        char first = Character.toLowerCase(word.charAt(0));
        return CONSONANTS.indexOf(first) != -1;
    }

    public static void main(String[] args) {
        // try с ресурсами сам закрывает потоки
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(new FileInputStream("files/pushkin.txt"), "UTF-8"));
             PrintWriter out = new PrintWriter("files/consonants.txt", "UTF-8")) {
            int lineNumber = 0;
            String line;
            while ((line = in.readLine()) != null) {
                lineNumber++;
                StringBuilder selected = new StringBuilder();
                int count = 0;
                // разделитель - один или несколько символов, которые не являются русскими буквами
                for (String word : line.split("[^а-яёА-ЯЁ]+")) {
                    // если строка начинается со знака, split даёт пустое слово
                    if (!word.isEmpty() && startsWithConsonant(word)) {
                        selected.append(word).append(" ");
                        count++;
                    }
                }
                String result = "Строка " + lineNumber + ": " + selected
                        + "(количество слов: " + count + ")";
                out.println(result);
                System.out.println(result);
            }
        } catch (IOException e) {
            System.out.println("Ошибка: " + e);
        }
    }
}
