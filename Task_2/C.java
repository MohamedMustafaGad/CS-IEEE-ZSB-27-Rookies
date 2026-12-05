
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class C {

    static BufferedReader br;
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreElements()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new FileReader("bcount.in"));
        PrintWriter out = new PrintWriter(new FileWriter("bcount.out"));
        StringBuilder sb = new StringBuilder();
        int N = Integer.parseInt(next());
        int Q = Integer.parseInt(next());

        int[] type1 = new int[N + 1];
        int[] type2 = new int[N + 1];
        int[] type3 = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            int type = Integer.parseInt(next());
            type1[i] = type1[i - 1];
            type2[i] = type2[i - 1];
            type3[i] = type3[i - 1];
            switch (type) {
                case 1:
                    type1[i]++;
                    break;
                case 2:
                    type2[i]++;
                    break;
                case 3:
                    type3[i]++;
                    break;
            }
        }

        for (int i = 1; i <= Q; i++) {
            int a = Integer.parseInt(next());
            int b = Integer.parseInt(next());

            sb.append(type1[b] - type1[a - 1]).append(" ").append(type2[b] - type2[a - 1]).append(" ").append(type3[b] - type3[a - 1]).append("\n");
        }
        out.print(sb);
        out.flush();
    }
}
