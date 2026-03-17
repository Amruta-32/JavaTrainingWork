package JavaTrainingWork;
import java.util.Scanner;
public class PowerofNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = sc.nextInt();
        int exponent = sc.nextInt();

        int result = 1;
        for (int i = 0; i < exponent; i++) {
            result =result*base;
        }
        
        System.out.println(result);
        sc.close();
    }
}
