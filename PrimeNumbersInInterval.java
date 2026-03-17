package JavaTrainingWork;

import java.util.Scanner;

public class PrimeNumbersInInterval {

    // Method to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1) return false; // 0, 1, and negatives are not prime
        if (num == 2) return true;  // 2 is prime
        if (num % 2 == 0) return false; // Even numbers > 2 are not prime

        // Check divisors up to sqrt(num)
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input lower and upper bounds
            System.out.print("Enter lower bound: ");
            int lower = sc.nextInt();

            System.out.print("Enter upper bound: ");
            int upper = sc.nextInt();

            // Swap if lower > upper
            if (lower > upper) {
                int temp = lower;
                lower = upper;
                upper = temp;
            }

            System.out.println("Prime numbers between " + lower + " and " + upper + " are:");

            boolean found = false;
            for (int i = lower; i <= upper; i++) {
                if (isPrime(i)) {
                    System.out.print(i + " ");
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No prime numbers found in this range.");
            } else {
                System.out.println();
            }

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }
}
