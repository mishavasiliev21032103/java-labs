package lr3;

// Массив из 10 прописных согласных букв английского алфавита
public class Task8 {
    public static void main(String[] args) {
        char[] letters = new char[10];
        char letter = 'A';
        int i = 0;
        while (i < letters.length) {
            // indexOf возвращает -1, если буквы нет в строке гласных
            if ("AEIOU".indexOf(letter) == -1) {
                letters[i] = letter;
                i++;
            }
            letter++;
        }
        for (char c : letters) {
            System.out.print(c + " ");
        }
        System.out.println();
    }
}
