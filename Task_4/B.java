import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class B{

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
        int[]t = new int[n];
        int aliceBarPointer = 0;
        int bobBarPointer = n - 1;
        int aliceCounter = 0, bobCounter = 0;
        int aliceTime = 0, bobTime = 0;

        for(int i = 0; i < n; i++){
            t[i] = Integer.parseInt(next());
        }

        while(aliceBarPointer <= bobBarPointer){
            if(aliceTime <= bobTime){
                aliceTime += t[aliceBarPointer++];
                aliceCounter++;
            } else {
                bobTime += t[bobBarPointer--];
                bobCounter++;
            }
        }

        System.out.println(aliceCounter + " " + bobCounter);

    }
}