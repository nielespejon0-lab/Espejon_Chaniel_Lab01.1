package PRORGAMMMING_ZERO_ONE;

import java.util.Scanner;

class NameSearch {
    public static void main(String[] args) {
        String[] names = {"Ana", "Ben", "Cara", "Dan", "Ella"};
        Scanner sc = new Scanner(System.in);
        System.out.print("Search for a name: ");
        String target = sc.nextLine();

        int position = -1;
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals(target)) {
                position = i;
                break;
            }
        }

        if (position != -1) {
            System.out.println("Found at index " + position);
        } else {
            System.out.println("Not found");
        }

        System.out.println("Names in reverse order:");
        int last = names.length - 1;
        while (last >= 0) {
            System.out.println(names[last]);
            last--;
        }

        sc.close();
    }
}