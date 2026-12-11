import java.util.Scanner;

public class A{
    public static void main(String [] args){
        Scanner s = new Scanner(System.in);
        int num = s.nextInt();
        System.out.print(recursion(num));
    }
    static long recursion (int number) {
        if (number <= 1){
            return 1;
        }
        return number * recursion(number - 1);
    }
}