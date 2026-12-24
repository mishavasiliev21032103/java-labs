package timus.task_1001;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Locale;
import java.util.StringTokenizer;

// 1001. Обратный корень: читаем все числа и выводим корни с конца
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        ArrayList<Long> numbers = new ArrayList<>();
        String line;
        while ((line = in.readLine()) != null) {
            StringTokenizer tokens = new StringTokenizer(line);
            while (tokens.hasMoreTokens()) {
                numbers.add(Long.parseLong(tokens.nextToken()));
            }
        }
        PrintWriter out = new PrintWriter(System.out);
        for (int i = numbers.size() - 1; i >= 0; i--) {
            // Locale.US нужен, чтобы дробная часть отделялась точкой
            out.printf(Locale.US, "%.4f%n", Math.sqrt(numbers.get(i)));
        }
        out.flush();
    }
}
