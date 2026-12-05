
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class E {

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
        int m = Integer.parseInt(next());

        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = Long.parseLong(next());
        }

        long[] b = new long[m];
        for (int j = 0; j < m; j++) {
            b[j] = Long.parseLong(next());
        }

        long minR = 0;

        for (int i = 0; i < n; i++) {
            long city = a[i];

            int low = 0;
            int high = m - 1;
            int index = m;

            while (low <= high) {
                int mid = low + (high - low) / 2;
                if (b[mid] >= city) {
                    index = mid;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            long distRight = (long) Math.pow(10, 18);
            long distLeft = (long) Math.pow(10, 18);

            if (index < m) {
                distRight = b[index] - city;
            }

            if (index > 0) {
                distLeft = city - b[index - 1];
            }

            long closestTowerDist = Math.min(distLeft, distRight);
            minR = Math.max(minR, closestTowerDist);
        }
        System.out.println(minR);
    }
}
