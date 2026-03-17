package JavaTrainingWork;

import java.util.Scanner;

public class RootsQuadEquation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter coeficient of a,b,c");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        double d = b*b - 4*a*c;
        if(d>0) {
            double r1 = (-b + Math.sqrt(d) /(2*a));
            double r2 = (-b - Math.sqrt(d) /(2*a));
            System.out.format("Roots are real and distinct %.2f  %.2f" , r1,r2);
        }
        else if (d==0) {
            double r1 = -b /(2*a);
            System.out.println("Roots are real and equal" + r1);
            
        } else {
            double real = -b /(2*a);
            double imaginary = Math.sqrt(-d)/(2*a);
            System.out.println("Roots are complex" +real +" "+imaginary);
        }
        sc.close();
    }
}
