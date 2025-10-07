import java.util.ArrayList;
import java.util.List;

public class StringSplitter {
    public static List<String> partsByPartSize(String s, int partSize) {
        List<String> parts = new ArrayList<>();
        if (s == null || s.isEmpty()) {
            return parts;
        }
        if (partSize <= 0) {
            return parts;
        }

        for (int i = 0; i < s.length(); i += partSize) {
            int end = i + partSize;
            if (end > s.length()) {
                end = s.length();
            }
            parts.add(s.substring(i, end));
        }
        return parts;
    }

    public static void main(String[] args) {
        String text = "Тестовая строка, чтобы проверить разделение строки‍";
        int partSize = 5;
        List<String> parts = partsByPartSize(text, partSize);
        for (String p : parts) {
            System.out.println(p);
        }
    }
}