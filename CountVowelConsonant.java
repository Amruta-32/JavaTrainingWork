package JavaTrainingWork;

import java.util.Scanner;

public class CountVowelConsonant {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s = sc.nextLine();
        int count1=0,count2=0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'a' ||s.charAt(i) == 'e' ||s.charAt(i) == 'i' ||s.charAt(i) == 'o' ||s.charAt(i) == 'u' ) {
                count1++;
            }
            else if(s.charAt(i) == ' '){
                continue;
            }
            else{
                count2++;
            }
        }
        System.out.println("Consonant ="+count2+"Vowels = "+count1);
        sc.close();
    }
}
