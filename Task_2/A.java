
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class A {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    public static void main(String[] args) throws IOException {
        String tok = next();
        int n = Integer.parseInt(tok);
        int q = Integer.parseInt(next());

        long[] x = new long[n + 1];             // 0 3 2 4 5  1  1  5  3 
        long[] referrence = new long[n + 1];    // 0 3 5 9 14 15 16 21 24
        x[0] = 0;
        referrence[0] = 0;
        for (int i = 1; i < n + 1; i++) {

            x[i] = Long.parseLong(next());
            referrence[i] = referrence[i - 1] + x[i];

        }

        for (int j = 0; j < q; j++) {
            int a = Integer.parseInt(next());
            int b = Integer.parseInt(next());
            // System.out.print(referrence[b] + " ");
            // System.out.println(referrence[a - 1]);
            sb.append(referrence[b] - referrence[a - 1] + "\n");
        }
        System.out.println(sb);

    }
}
