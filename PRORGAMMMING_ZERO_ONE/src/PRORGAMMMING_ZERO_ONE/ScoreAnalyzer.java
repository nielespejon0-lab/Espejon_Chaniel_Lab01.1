package PRORGAMMMING_ZERO_ONE;

class ScoreAnalyzer {
    public static void main(String[] args) {
        int[] scores = {85, 90, 78, 92, 88};
        int sum = 0;
        int highest = scores[0];
        int lowest = scores[0];
        int highestPos = 0;
        int passed = 0;

        System.out.println("=== SCORE ANALYZER ===");

        for (int i = 0; i < scores.length; i++) {
            String bar = "";
            for (int s = 0; s < scores[i] / 10; s++) {
                bar = bar + "😁";
            }
            System.out.println("Score " + (i + 1) + ": " + scores[i] + "  " + bar);

            sum += scores[i];

            if (scores[i] > highest) {
                highest = scores[i];
                highestPos = i;
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
            }
            if (scores[i] >= 75) {
                passed++;
            }
        }

        double average = (double) sum / scores.length;

        System.out.println();
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.println("Range: " + (highest - lowest));
        System.out.println("Top scorer is student number " + (highestPos + 1));
        System.out.println("Passed (75 and up): " + passed + " of " + scores.length);
    }
}
