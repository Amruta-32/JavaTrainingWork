package JavaTrainingWork;

import java.util.Scanner;

public class FindAsciiValue {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         Character ch = sc.next().charAt(0);
         System.out.println((int)ch);

        sc.close();
    }
}
