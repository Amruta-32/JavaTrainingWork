package JavaTrainingWork;

import java.util.Scanner;

public class CharacterFrequency {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int count=0;
        for (int i = 0; i < s.length(); i++) {
            count++;
        }
        System.out.println(count);
    sc.close();
}    
}
