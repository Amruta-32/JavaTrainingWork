package JavaTrainingWork;

import java.util.Scanner;

public class ArmstrongBetweenIntervals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter lower limit: ");
        int low = sc.nextInt();

        System.out.print("Enter upper limit: ");
        int high = sc.nextInt();

        System.out.println("Armstrong numbers between " + low + " and " + high + " are:");

        for (int num = low; num <= high; num++) {
            if (isArmstrong(num)) {
                System.out.print(num + " ");
            }
        }

        sc.close();
    }

    // Method to check if a number is Armstrong
    public static boolean isArmstrong(int num) {
        int original = num;
        int sum = 0;
        int digits = String.valueOf(num).length(); // count digits

        while (num > 0) {
            int digit = num % 10;
            sum += Math.pow(digit, digits);
            num /= 10;
        }

        return sum == original;
    }
}
