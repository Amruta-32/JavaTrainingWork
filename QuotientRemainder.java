package JavaTrainingWork;

import java.util.Scanner;

public class QuotientRemainder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        try {
           System.out.println(a/b);
           System.out.println(a%b);
        } catch (ArithmeticException e) {
            System.out.println("can't divide by zero" );
        }
        sc.close();
    }
}
