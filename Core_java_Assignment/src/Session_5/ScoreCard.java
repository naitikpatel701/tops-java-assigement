package Session_5;

public class ScoreCard {

    public static void main(String[] args) {

        // =====================================
        // 1. AHMEDABAD LIONS - BATTER SCORECARD
        // =====================================

        String[] batterNames = {
            "Rohit",
            "Virat",
            "Dhoni",
            "Hardik",
            "Rahul",
            "Gill"
        };

        int[] batterRuns = {
            45, 18, 7, 33, 1, 25
        };

        System.out.println("=================================");
        System.out.println("       AHMEDABAD LIONS");
        System.out.println("=================================");

        System.out.println("Batter Name\tRuns");

        for (int i = 0; i < batterNames.length; i++) {

            System.out.println(
                batterNames[i] + "\t\t" + batterRuns[i]
            );
        }


        // =====================================
        // top 2. TOTAL, TOP SCORER AND AVERAGE
        // =====================================

        // Enhanced for loop - Total runs

        int totalRuns = 0;

        for (int runs : batterRuns) {

            totalRuns = totalRuns + runs;
        }

        System.out.println("\nTotal Runs: " + totalRuns);


        // Indexed loop - Find top scorer

        int highestRuns = batterRuns[0];
        String topScorer = batterNames[0];

        for (int i = 1; i < batterRuns.length; i++) {

            if (batterRuns[i] > highestRuns) {

                highestRuns = batterRuns[i];
                topScorer = batterNames[i];
            }
        }

        System.out.println("Top Scorer: " + topScorer);
        System.out.println("Highest Runs: " + highestRuns);


        // Average runs

        double average = (double) totalRuns / batterRuns.length;

        System.out.println("Average Runs: " + average);


        // Count batters scoring 30 or more

        int count = 0;

        for (int runs : batterRuns) {

            if (runs >= 30) {

                count++;
            }
        }

        System.out.println("Batters Scoring 30 or More: " + count);


        // =====================================
        // 3. SURAT STRIKERS - 2D ARRAY
        // =====================================

        int[][] strikersOvers = {

            {6, 6, 0, 4, 6, 3},
            {2, 4, 6, 6, 6, 2},
            {6, 6, 6, 2, 4, 4},
            {6, 4, 6, 4, 6, 2},
            {4, 6, 2, 6, 3, 2}

        };

        System.out.println("\n=================================");
        System.out.println("        SURAT STRIKERS");
        System.out.println("=================================");

        int inningsTotal = 0;

        for (int i = 0; i < strikersOvers.length; i++) {

            int overTotal = 0;

            System.out.print("Over " + (i + 1) + ": ");

            for (int j = 0; j < strikersOvers[i].length; j++) {

                System.out.print(strikersOvers[i][j] + " ");

                overTotal = overTotal + strikersOvers[i][j];
            }

            System.out.println("| Over Total: " + overTotal);

            inningsTotal = inningsTotal + overTotal;
        }

        System.out.println("\nStrikers Total Runs: " + inningsTotal);


        // =====================================
        // 4. MATCH RESULT
        // =====================================

        System.out.println("\n=================================");
        System.out.println("          MATCH RESULT");
        System.out.println("=================================");

        if (totalRuns > inningsTotal) {

            int difference = totalRuns - inningsTotal;

            System.out.println(
                "Ahmedabad Lions won by " + difference + " runs"
            );

        } else if (inningsTotal > totalRuns) {

            int difference = inningsTotal - totalRuns;

            System.out.println(
                "Surat Strikers won by " + difference + " runs"
            );

        } else {

            System.out.println("Match tied");
        }

    }
}
