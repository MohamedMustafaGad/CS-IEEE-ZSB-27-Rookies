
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
        int n = Integer.parseInt(next());
        long t = Long.parseLong(next());
        long[] k = new long[n];
        long maxTime = 0;  //slowest machine to produce one product
        for (int i = 0; i < n; i++) {
            k[i] = Long.parseLong(next());
            maxTime = Math.max(maxTime, k[i]);
        }

        long minK = 0;
        long maxK = maxTime * t; // I supposed here that the maximum time can be reached if the slowest machime make the all work
        // long midK;
        long ans = maxK;
        while (minK <= maxK) {
            long noPorducts = 0;
            long midK = minK + (maxK - minK) / 2;
            for (int i = 0; i < n; i++) {
                noPorducts += midK / k[i];
                if (noPorducts >= t) {
                    break;
                }
            }
            if (t <= noPorducts) {
                maxK = midK - 1;
                ans = midK;
            } else {
                minK = midK + 1;
            }

        }
        System.out.println(ans);
    }
}
