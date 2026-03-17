package JavaTrainingWork;

import java.util.Scanner;

public class CheckPalindrome {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
     String s = sc.next();
     String s1 ="";
     for (int i = s.length(); i>0; i--) {
        s1 = s1+s.charAt(i);
     }
     if (s == s1) {
        System.out.println("Palindrome");
     }
     else{
        System.out.println("not Palindrome");
     }
    sc.close();
}    
}
