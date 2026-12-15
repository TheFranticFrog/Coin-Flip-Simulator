import java.util.Scanner;
import java.util.Random;


public class CoinFlipSimulator {



    private static final Random random = new Random();
    private static final String HEADS = "Heads";
    private static final String TAILS = "Tails";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Coin flipping simulator");

        //init vars
        int flips = getFlips(scanner);
        String[] results = runCoinFlips(flips);
        displayResults(results, flips);

        scanner.close();

    }

    private static int getFlips(Scanner scanner) {
        System.out.print("Number of coin flips (1 to 999999999):");
        String input = scanner.nextLine().trim();


        if (input.isEmpty()) {
            return 0;
        }

        try {
            int flips = Integer.parseInt(input);

            if (flips < 1 || flips > 999999999) {
                System.out.println("Out of range, defaulting to nothing");
                return 0;

            }

            return flips;
        } catch (NumberFormatException e) {
            System.out.println("No flips?");
            return 0;
        }


    }

    private static String[] runCoinFlips(int flips) {
        String[] results = new String[flips];

        //loop until quota, record
        for (int i = 0; i < flips; i++) {
            boolean isHeads = random.nextBoolean();
            results[i] = isHeads ? HEADS : TAILS;
            System.out.println((i + 1) + " " + results[i]);
        }

        return results;
    }

    private static void displayResults(String[] results, int flips) {
        System.out.println("Results: ");

        int heads = 0;
        int tails = 0;
        for (String result : results) {
            if (result.equals(HEADS)) heads++;
            else tails++;
        }

        //print out totals
        System.out.println("Total: " + flips);
        System.out.println("Heads: " + heads);
        System.out.println("Tails: " + tails);
        System.out.println();

        //calculate max consecutive heads
        int currentStreak = 0;
        int maxConsecutiveHeads = 0;
        for (int i = 0; i < flips; i++) {
            if (results[i].equals(HEADS)) {
                currentStreak++;
            } else {
                currentStreak = 0;
            }


            //log streak
            if (currentStreak > maxConsecutiveHeads) {
                maxConsecutiveHeads = currentStreak;
            }
        }

        //report
        System.out.println("(" + String.join(", ", results)+")");
        System.out.println();
        System.out.println("Heads streak of " + maxConsecutiveHeads);


    }
}



