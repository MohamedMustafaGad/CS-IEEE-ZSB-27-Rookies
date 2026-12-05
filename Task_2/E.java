import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class E {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static String next() throws IOException {
        while (st == null || !st.hasMoreElements()) {
            String line = br.readLine();
            if (line == null) return null;
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(next());
        int k = Integer.parseInt(next());
        int q = Integer.parseInt(next());

        int[] l = new int[n];
        int[] r = new int[n];
        int maxValue = 1;
        int minValue = 0;

        for (int i = 0; i < n; i++) {
            l[i] = Integer.parseInt(next());
            r[i] = Integer.parseInt(next());
            if (r[i] > maxValue) maxValue = r[i];
            if (l[i] < minValue) minValue = l[i];
        }

        int[] a = new int[q];
        int[] b = new int[q];
        for (int i = 0; i < q; i++) {
            a[i] = Integer.parseInt(next());
            b[i] = Integer.parseInt(next());
            if (b[i] > maxValue) maxValue = b[i];
            if (a[i] < minValue) minValue = a[i];
        }

        int len = maxValue - minValue + 1;
        int[] difference = new int[len + 2];
        for (int i = 0; i < n; i++) {
            int startIndex = l[i] - minValue + 1;
            int endIndex = r[i] - minValue + 1;
            difference[startIndex]++;
            difference[endIndex + 1]--;
        }

        int[] pref = new int[len + 1];
        int currentRecipes = 0;
        for (int i = 1; i <= len; i++) {
            currentRecipes += difference[i];
            pref[i] = pref[i - 1] + (currentRecipes >= k ? 1 : 0);
        }

        for (int i = 0; i < q; i++) {
            int startIndex = a[i] - minValue + 1;
            int endIndex = b[i] - minValue + 1;
            sb.append(pref[endIndex] - pref[startIndex - 1] + "\n");
        }

        System.out.print(sb);
    }
}