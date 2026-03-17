package JavaTrainingWork;

import java.util.Scanner;

public class StringNullCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // String s = null;
        String s = sc.next();
        System.out.println(s==null ? " null" : "not null" );
        sc.close();
    }
}
