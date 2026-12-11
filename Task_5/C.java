
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class C{
    
    static long totalSum = 0;
    static long[] weights;
    public static void main(String [] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        weights = new long[n];
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            weights[i] = Long.parseLong(st.nextToken());
            totalSum += weights[i];
        }

        func(0, 0L, n);

        System.out.println(minDiff);
        
    }

    static long minDiff = Long.MAX_VALUE;
    static void func(int index, long currentSum, int n){
        if(index == n){
            long diff = Math.abs(totalSum - 2L * currentSum);
            if(diff < minDiff){
                minDiff = diff;
            }
            return;
        }
        func(index + 1, currentSum + weights[index], n);

        func(index + 1, currentSum, n);
    }
}