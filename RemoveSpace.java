package JavaTrainingWork;

import java.util.Scanner;

public class RemoveSpace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
      System.out.println(s.replaceAll("\\s+",""));
    sc.close();
    }
}
