import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class C{
    
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()){
            String line = br.readLine();
            if(line == null) {
                return null;
            }
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    public static void main(String [] args) throws IOException{
        int t = Integer.parseInt(next());
        
        for(int i = 0; i < t; i++){
            int n = Integer.parseInt(next());
            int k = Integer.parseInt(next());

            int[] a = new int[n];
            int[] total = new int[n+1];

            for(int j = 0; j < n; j++){
                a[j] = Integer.parseInt(next());
                total[a[j]]++;
            }

            boolean possible = true;
            int[] limit = new int[n + 1];
            for (int v = 1; v <= n; v++) {
                if (total[v] % k != 0) {
                    possible = false;
                    break;
                }
                limit[v] = total[v] / k;
            }

            if (!possible) {
                sb.append(0).append('\n');
                continue;
            }

            int[] freq = new int[n + 1];
            int left = 0;
            long ans = 0;

            for (int right = 0; right < n; right++) {
                int val = a[right];
                freq[val]++;

                while (freq[val] > limit[val]) {
                    freq[a[left]]--;
                    left++;
                }

                ans += (right - left + 1L);
            }

            sb.append(ans).append('\n');
        }
        System.out.println(sb);
        }
    }
