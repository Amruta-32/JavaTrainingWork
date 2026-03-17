package JavaTrainingWork;

import java.util.Arrays;

public class LexicographicSort {
    public static void main(String[] args) {
        String[] words = {"banana", "apple", "grape", "orange", "kiwi"};

        // Sort lexicographically
        Arrays.sort(words);

        System.out.println("Sorted words:");
        for (String word : words) {
            System.out.println(word);
        }
    }
}

