
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class B {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static String next() throws IOException{
        while (st == null || !st.hasMoreElements()){
            String line = br.readLine();
            if (line == null){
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
            int q = Integer.parseInt(next());
            int []arr = new int[n+1];
            long []pastSum = new long[n+1];
            for(int j = 1; j <= n; j++){
                arr[j] = Integer.parseInt(next());
                pastSum[j] = pastSum[j-1] + arr[j];
            }
            for(int m = 0; m < q; m++){
                int l = Integer.parseInt(next());
                int r = Integer.parseInt(next());
                int k = Integer.parseInt(next());

                if((pastSum[n] 
                - pastSum[r] 
                + pastSum[l - 1] 
                + (((long)r - l + 1)*k)) % 2 == 0){
                    sb.append("NO\n");
                } else {
                    sb.append("YES\n");
                }
            }

        }
        System.out.println(sb);

    }
}