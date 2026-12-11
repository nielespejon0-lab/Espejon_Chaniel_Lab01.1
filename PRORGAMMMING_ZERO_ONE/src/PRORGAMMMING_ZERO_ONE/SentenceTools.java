package PRORGAMMMING_ZERO_ONE;

import java.util.Scanner;

class SentenceTools {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        sentence = sentence.trim();

        System.out.println();
        System.out.println("Characters : " + sentence.length());

        String[] words = sentence.split(" ");
        int wordCount = 0;
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > 0) {
                wordCount++;
            }
        }
        System.out.println("Words      : " + wordCount);

        System.out.println("Dashed     : " + sentence.replace(" ", "-"));

        System.out.println("UPPERCASE  : " + sentence.toUpperCase());

        System.out.println("lowercase  : " + sentence.toLowerCase());

        String longest = "";
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }
        System.out.println("Longest    : " + longest + " (" + longest.length() + " letters)");

        String acronym = "";
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > 0) {
                acronym = acronym + words[i].charAt(0);
            }
        }
        System.out.println("Acronym    : " + acronym.toUpperCase());

        System.out.println("No spaces  : " + sentence.replace(" ", "").length() + " characters");

        System.out.println("Word list  :");
        int number = 1;
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > 0) {
                System.out.println("  " + number + ". " + words[i]);
                number++;
            }
        }

        sc.close();
    }
}
