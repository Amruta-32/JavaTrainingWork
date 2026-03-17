package JavaTrainingWork;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class RoundNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x = sc.nextFloat();
        int n = sc.nextInt();
        BigDecimal bd = new BigDecimal(Double.toString(x));
        bd = bd.setScale(n,RoundingMode.HALF_UP);
        System.out.println(bd.doubleValue());

        System.out.println();
        sc.close();
    }
}
