
import java.util.Scanner;

public class D {

    static int distance = 0;
    static String s1;
    static String s2;
    static int total = 0;
    static int valid = 0;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        s1 = in.nextLine();
        s2 = in.nextLine();
        // System.out.println(s1.length());
        // System.out.println(s2);
        for (int i = 0; i < s1.length(); i++) {
            // System.out.println(s1.charAt(i));
            if (s1.charAt(i) == '+') {
                distance++;
            } else if (s1.charAt(i) == '-') {
                distance--;
            }
        }
        // System.out.println(distance);
        func(0,0);

        double result = (double) valid / total;
        System.out.printf("%.12f%n", result);
        in.close();

    }

    static void func(int index, int currentPos) {
        if(index == s2.length()){
            total++;
            if(currentPos == distance){
                valid++;
            }
            return;
        }
        char character = s2.charAt(index);
        if(character == '+'){
            func(index + 1, currentPos + 1);
        } else if (character == '-'){
            func(index + 1, currentPos - 1);
        } else if (character == '?'){
            func(index + 1, currentPos + 1);
            func(index + 1, currentPos - 1);
        }
    }
}
