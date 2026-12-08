
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class E {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        long x = Long.parseLong(st.nextToken());

        long[] a = new long[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            a[i] = Long.parseLong(st.nextToken());
        }

        int left = 0;
        long currentSum = 0;
        long count = 0;

        for (int right = 0; right < n; right++) {
            currentSum += a[right];

            while (currentSum > x && left <= right) {
                currentSum -= a[left];
                left++;
            }

            if (currentSum == x) {
                count++;
            }
        }

        System.out.println(count);
    }
}
