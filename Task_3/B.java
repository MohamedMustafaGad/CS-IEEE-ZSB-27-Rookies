
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class B {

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
        int n = Integer.parseInt(next());
        int[] x = new int[n];

        for (int i = 0; i < n; i++) {
            x[i] = Integer.parseInt(next());
        }

        Arrays.sort(x);
        // for (int qq : x) {
        //     System.out.println(qq);
        // }

        long q = Long.parseLong(next());

        for (long i = 0; i < q; i++) {
            long m = Long.parseLong(next());
            sb.append(binarySearch(x, m) + "\n");
        }
        System.out.println(sb);
    }

    static int binarySearch(int[] arr, long target) {
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] <= target) {
                low = mid + 1;
            } else {
                ans = mid;
                high = mid - 1;
            }
        }
        return ans;
    }
}
