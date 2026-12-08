
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class F {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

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
        int n = Integer.parseInt(next());
        long x = Long.parseLong(next());

        long[] pairs = new long[n];
        for (int i = 0; i < n; i++) {
            long val = Long.parseLong(next());
            pairs[i] = (val << 32) | (i + 1L);
        }

        Arrays.sort(pairs);

        int left = 0;
        int right = n - 1;

        while (left < right) {
            long valLeft = pairs[left] >>> 32;
            long valRight = pairs[right] >>> 32;
            long sum = valLeft + valRight;

            if (sum == x) {
                int idx1 = (int) pairs[left];
                int idx2 = (int) pairs[right];
                System.out.println(idx2 + " " + idx1);
                return;
            } else if (sum < x) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println("IMPOSSIBLE");
    }
}
