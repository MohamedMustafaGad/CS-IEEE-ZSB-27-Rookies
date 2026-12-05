import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreElements()) {
            String line = br.readLine();
            if (line == null) return null;
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    public static void main(String [] args) throws IOException{
        int n = Integer.parseInt(next());
        int[] a = new int[n];

        for(int i = 0; i < n; i++){
            a[i] = Integer.parseInt(next());
        }

        int[] pref = new int[n];
        int[] suff = new int[n];

        pref[0] = a[0];

        for(int i = 1; i < n; i++){
            int x = pref[i - 1];
            int y = a[i];
            while (y != 0){
                int temp = y;
                y = x % y;
                x = temp;
            }
            pref[i] = x;
        }

        suff[n-1] = a [n - 1];
        for ( int i = n - 2; i >= 0; i--){
            int x  = suff[i + 1], y = a[i];
            while (y != 0){
                int temp = y;
                y = x % y;
                x = temp;
            }
            suff[i] = x;
        }

        int ans = 1;
        for(int i = 0; i < n; i++){
            int currentGcd;
            if(i == 0){
                currentGcd = suff[1];
            } else if (i == n - 1){
                currentGcd = pref[n - 2];
            } else {
                int x = pref[i - 1];
                int y = suff[i + 1];
                while (y != 0){
                    int temp = y;
                    y = x % y;
                    x = temp;
                }
                currentGcd = x;
            }
            if(currentGcd > ans){
                ans = currentGcd;
            }
        }
        System.out.println(ans);
    }
}