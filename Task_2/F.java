import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.StringTokenizer;

public class F{
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    static String next() throws IOException{
        while (st == null || !st.hasMoreElements()){
            String line = br.readLine();
            if(line == null){
                return null;
            }
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    public static void main(String [] args) throws IOException{
        int N = Integer.parseInt(next());
        long[] arr1 = new long[N];
        long[] arr11 = new long[N+1];
        long[] arr22 = new long[N+1];
        for(int i = 0; i < N; i++){
            arr1[i] = Long.parseLong(next());
        }
        long[] arr2 = Arrays.copyOf(arr1, N);
        Arrays.sort(arr2);
        for(int i = 1; i <= N; i++){
            arr11[i] = arr11[i-1] + arr1[i-1];
            arr22[i] = arr22[i-1] + arr2[i-1];
        }

        int Q = Integer.parseInt(next());
        for(int i = 0; i < Q; i++){
            int type = Integer.parseInt(next());
            int l = Integer.parseInt(next());
            int r = Integer.parseInt(next());

            switch(type){
                case 1:
                    sb.append(arr11[r] - arr11[l-1] + "\n");
                    break;
                case 2:
                    sb.append(arr22[r] - arr22[l-1] + "\n");
                    break;
                }
        }

        System.out.println(sb);
    }
}