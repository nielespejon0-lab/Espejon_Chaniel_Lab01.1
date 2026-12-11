package PRORGAMMMING_ZERO_ONE;

import java.util.Scanner;

class NameFormatter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your first name: ");
        String name = sc.nextLine();

        name = name.trim();

        if (name.length() == 0) {
            System.out.println("No name entered. Please run the program again.");
            sc.close();
            return;
        }

        System.out.println();
        System.out.println("+------------------------------+");
        System.out.println("|      NAME FORMATTER REPORT   |");
        System.out.println("+------------------------------+");

        System.out.println("Length       : " + name.length());

        System.out.println("First letter : " + name.charAt(0));

        System.out.println("Last letter  : " + name.charAt(name.length() - 1));

        System.out.println("UPPERCASE    : " + name.toUpperCase());
        System.out.println("lowercase    : " + name.toLowerCase());

        String proper = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
        System.out.println("Capitalized  : " + proper);

        String backwards = "";
        for (int i = name.length() - 1; i >= 0; i--) {
            backwards = backwards + name.charAt(i);
        }
        System.out.println("Backwards    : " + backwards);

        String lower = name.toLowerCase();
        int vowels = 0;
        for (int i = 0; i < lower.length(); i++) {
            if ("aeiou".indexOf(lower.charAt(i)) != -1) {
                vowels++;
            }
        }
        System.out.println("Vowels       : " + vowels);
        System.out.println("Consonants   : " + (name.length() - vowels));

        if (name.equalsIgnoreCase(backwards)) {
            System.out.println("Palindrome   : Yes, it reads the same both ways!");
        } else {
            System.out.println("Palindrome   : No");
        }

        System.out.println();
        System.out.println("Nice to meet you, " + proper + "!");
        sc.close();
    }
}