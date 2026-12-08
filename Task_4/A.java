import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class A{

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

    public static void main(String [] args) throws IOException{
        int n = Integer.parseInt(next());
        long t = Long.parseLong(next());

        int[] a = new int[n];
        int counter = 0;
        long remaining = t;
        int left = 0;

        for(int right = 0; right < n; right++){
            a[right] = Integer.parseInt(next());
            remaining -= a[right];

            while(remaining < 0 && left <= right){
                remaining += a[left];
                left++;
            }

            int current = right -left + 1;
            if (current > counter){
                counter = current;
            }
        }
        System.out.println(counter);
    }
}