
import java.util.Scanner;

public class B {

    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        recursion(num);
        System.out.println(sb);
    }

    static void recursion(int number) {
        sb.append(number + " ");
        if (number == 1) {
            //do nothing
        } else if (number % 2 == 0) {
            recursion(number / 2);
        } else {
            recursion((number * 3) + 1);
        }
    }
}
