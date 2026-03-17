package JavaTrainingWork;

import java.util.Scanner;

public class PrimeNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        if (n<=1) {
            System.out.println("Non-prime");
        }
        if (n==2) {
            System.out.println("Prime");
        }
        
        for (int i = 2; i*i <= n; i=i+2) {
            if (n%i ==0 ) {
            System.out.println("Non-prime");
            }
            else{
            System.out.println("Prime");

            }
        }
        sc.close();
    }
}
