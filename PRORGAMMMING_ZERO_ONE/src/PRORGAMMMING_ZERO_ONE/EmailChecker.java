package PRORGAMMMING_ZERO_ONE;

import java.util.Scanner;

class EmailChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        email = email.trim();

        if (email.contains("@") && email.endsWith(".com")) {

            int at = email.indexOf("@");

            String username = email.substring(0, at);

            System.out.println("Valid! Username: " + username);

            String domain = email.substring(at + 1);
            System.out.println("Domain         : " + domain);

            System.out.println("Username length: " + username.length());

            if (username.length() == 0) {
                System.out.println("Warning: nothing is typed before the @ sign.");
            }

            if (email.lastIndexOf("@") != at) {
                System.out.println("Warning: more than one @ sign was found.");
            }

            if (domain.startsWith("school")) {
                System.out.println("Note: this looks like a school email address.");
            }
        } else {
            System.out.println("Invalid email");

            if (!email.contains("@")) {
                System.out.println("Reason: there is no @ sign.");
            }
            if (!email.endsWith(".com")) {
                System.out.println("Reason: it does not end with .com");
            }
        }

        sc.close();
    }
}
