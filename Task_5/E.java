
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class E {

    static char[] current;
    static int[] frequency = new int[26];
    static int n;
    static List<String> results = new ArrayList<>();
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.next();

        n = s.length();
        current = new char[s.length()];

        for (int i = 0; i < s.length(); i++) {
            frequency[s.charAt(i) - 'a']++;
        }

        func(0);

        sb.append(results.size() + "\n");
        for (String st : results) {
            sb.append(st + "\n");
        }
        System.out.println(sb);
    }

    static void func(int index) {
        if (index == n) {
            results.add(new String(current));
            return;
        }
        for (int i = 0; i < 26; i++) {
            if (frequency[i] > 0) {
                current[index] = (char) ('a' + i);
                frequency[i]--;

                func(index + 1);
                frequency[i]++;
            }
        }
    }
}
