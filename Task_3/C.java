
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class C {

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
        int N = Integer.parseInt(next());
        int M = Integer.parseInt(next());
        int K = Integer.parseInt(next());

        long[] H = new long[N];
        for (int i = 0; i < N; i++) {
            H[i] = Long.parseLong(next());
        }
        Arrays.sort(H);

        long[] B = new long[M];
        for (int i = 0; i < M; i++) {
            B[i] = Long.parseLong(next());
        }
        Arrays.sort(B);

        int counter = 0;
        int j = 0;
        for (int i = 0; i < N; i++) {
            while (j < M && H[i] > B[j]) {
                j++;
            }
            if (j == M) {
                break;
            }
            counter++;
            j++;
            if (counter == K) {
                break;
            }
        }
        System.out.println(counter >= K ? "Yes" : "No");
    }
}
