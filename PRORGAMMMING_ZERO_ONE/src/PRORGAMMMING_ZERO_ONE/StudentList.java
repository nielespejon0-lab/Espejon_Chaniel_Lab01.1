package PRORGAMMMING_ZERO_ONE;

import java.util.ArrayList;

class StudentList {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        String[] newcomers = {"Ana", "Ben", "Cara"};
        for (String person : newcomers) {
            students.add(person);
        }

        int total = students.size();
        System.out.println("Size: " + total);
        System.out.println(students);

        String dropped = "Ben";
        students.remove(dropped);
        System.out.println(students);

        String lookFor = "Ana";
        boolean present = students.contains(lookFor);
        System.out.println("Contains " + lookFor + ": " + present);
    }
}
