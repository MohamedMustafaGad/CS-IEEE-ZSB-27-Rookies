
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class D {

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
        int testCases = Integer.parseInt(next());

        for (int tc = 0; tc < testCases; tc++) {
            int n = Integer.parseInt(next());
            int[] w = new int[n];

            for (int i = 0; i < n; i++) {
                w[i] = Integer.parseInt(next());
            }

            int left = 0;
            int right = n - 1;
            long aliceSum = 0;
            long bobSum = 0;
            int ans = 0;

            while (left <= right) {
                if (aliceSum <= bobSum) {
                    aliceSum += w[left++];
                } else {
                    bobSum += w[right--];
                }

                if (aliceSum == bobSum) {
                    int eaten = left + (n - 1 - right);
                    if (eaten > ans) {
                        ans = eaten;
                    }
                }
            }

            System.out.println(ans);
        }
    }
}
